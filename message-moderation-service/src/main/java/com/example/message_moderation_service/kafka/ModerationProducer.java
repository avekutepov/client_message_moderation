package com.example.message_moderation_service.kafka;

import com.example.message_moderation_service.model.ModerationResultDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ModerationProducer {
    private final KafkaTemplate<String, Object> template;

    public ModerationProducer(KafkaTemplate<String, Object> template){
        this.template = template;
    }

    public void send(ModerationResultDTO result) {
        template.send("topic-2", result.clientId(), result);
    }
}
