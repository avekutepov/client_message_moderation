package com.example.message_moderation_service.kafka;

import com.example.message_moderation_service.model.ModerationResultDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ModerationProducer {

    private final KafkaTemplate<String, Object> template;

    public ModerationProducer(KafkaTemplate<String, Object> template) {
        this.template = template;
    }

    public void send(ModerationResultDTO result) {
        template.send("topic-2", result.clientId(), result)
                .whenComplete((res, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish result eventId={} err={}", result.eventId(), ex.toString(), ex);
                    } else {
                        log.debug("Published to topic-2 eventId={} offset={}",
                                result.eventId(),
                                res.getRecordMetadata().offset());
                    }
                });
    }
}
