package com.example.message_moderation_service.kafka;

import com.example.message_moderation_service.model.ClientRequestDTO;
import com.example.message_moderation_service.service.ModerationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    private final ModerationService service;

    public KafkaConsumer(ModerationService service) {
        this.service = service;
    }

    @KafkaListener(topics = "topic-1", groupId = "moderation-group")
    public void listen(ClientRequestDTO request){
        service.processEvent(request).subscribe();
        System.out.println(request);
    }
}
