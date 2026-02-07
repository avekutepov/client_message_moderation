package com.example.message_moderation_service.service;

import com.example.message_moderation_service.enums.ModerationStatus;
import com.example.message_moderation_service.kafka.ModerationProducer;
import com.example.message_moderation_service.model.ClientRequestDTO;
import com.example.message_moderation_service.model.ModerationResultDTO;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class ModerationService {
    private final ModerationProducer producer;
    private final ReactiveRedisTemplate<String, String> redis;

    public ModerationService(ModerationProducer producer, ReactiveRedisTemplate<String, String> redis){
        this.producer = producer;
        this.redis = redis;
    }

    public Mono<Void> processEvent(ClientRequestDTO request){
        String key = "processed:" + request.eventId();

        return redis.opsForValue()
                .setIfAbsent(key, "1", Duration.ofHours(24))
                .flatMap(success -> {
                    if (Boolean.TRUE.equals(success)) {
                        ModerationResultDTO result = new ModerationResultDTO(
                                request.clientId(),
                                request.eventId(),
                                ModerationStatus.PASSED
                        );
                        producer.send(result);
                        return Mono.empty();
                    }else {
                        System.out.println("Event " + request.eventId() + " уже обработан");
                        return Mono.empty();
                    }
                });
    }
}
