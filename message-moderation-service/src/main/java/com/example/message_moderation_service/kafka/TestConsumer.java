package com.example.message_moderation_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TestConsumer {
    @KafkaListener(topics = "test-topic", groupId = "demo-group")
    public void listen(String message){
        System.out.println(message);
    }
}
