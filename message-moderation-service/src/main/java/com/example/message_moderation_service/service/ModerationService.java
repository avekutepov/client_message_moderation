package com.example.message_moderation_service.service;

import com.example.message_moderation_service.client.EnrichmentClient;
import com.example.message_moderation_service.enums.ModerationStatus;
import com.example.message_moderation_service.kafka.ModerationProducer;
import com.example.message_moderation_service.model.ClientRequestDTO;
import com.example.message_moderation_service.model.ModerationResultDTO;
import com.example.message_moderation_service.rules.ModerationRuleEngine;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Service
public class ModerationService {
    private final ModerationProducer producer;
    private final ReactiveRedisTemplate<String, String> redis;
    private final EnrichmentClient enrichmentClient;
    private final ModerationRuleEngine ruleEngine;

    public ModerationService(ModerationProducer producer,
                             ReactiveRedisTemplate<String, String> redis,
                             EnrichmentClient enrichmentClient,
                             ModerationRuleEngine ruleEngine){
        this.producer = producer;
        this.redis = redis;
        this.enrichmentClient = enrichmentClient;
        this.ruleEngine = ruleEngine;
    }

    public Mono<Void> processEvent(ClientRequestDTO event) {
        String idempotencyKey = "processed:" + event.eventId();

        return redis.opsForValue()
                .setIfAbsent(idempotencyKey, "1", Duration.ofHours(24))
                .flatMap(isNew -> {
                    if (!Boolean.TRUE.equals(isNew)) {
                        log.warn("Duplicate event ignored: eventId={}", event.eventId());
                        return Mono.empty();
                    }

                    return enrichmentClient.getEnrichment(event.clientId(), event.category())
                            .doOnNext(enriched ->
                                    log.debug("Enriched data: eventId={}, enriched={}", event.eventId(), enriched)
                            )
                            .flatMap(enriched -> {
                                var ctx = new com.example.message_moderation_service.model.ModerationContext(event, enriched);

                                return ruleEngine.isAllowed(ctx)
                                        .flatMap(allowed -> {
                                            if (!allowed) {
                                                log.info("Moderation rejected by rules: eventId={}", event.eventId());
                                                return Mono.empty();
                                            }

                                            ModerationResultDTO result = new ModerationResultDTO(
                                                    event.eventId(),
                                                    event.clientId(),
                                                    ModerationStatus.PASSED,
                                                    enriched
                                            );

                                            producer.send(result);

                                            log.info("Published moderation result: eventId={}, status={}",
                                                    event.eventId(), result.status());

                                            return Mono.empty();
                                        });
                            });
                });
    }
}
