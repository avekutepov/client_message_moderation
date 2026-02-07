package com.example.message_moderation_service.kafka;

import com.example.message_moderation_service.model.ClientRequestDTO;
import com.example.message_moderation_service.service.ModerationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaConsumer {

    private final ModerationService service;

    public KafkaConsumer(ModerationService service) {
        this.service = service;
    }

    @KafkaListener(
            topics = "topic-1",
            groupId = "moderation-group",
            concurrency = "8"
    )
    public void listen(ClientRequestDTO request, org.springframework.kafka.support.Acknowledgment ack) {

        service.processEvent(request)
                .doOnSuccess(v -> {
                    ack.acknowledge();
                    log.debug("ACK eventId={}", request.eventId());
                })
                .doOnError(e -> {
                    log.error("Processing failed eventId={} err={}", request.eventId(), e.toString(), e);
                })
                .subscribe();
    }
}
