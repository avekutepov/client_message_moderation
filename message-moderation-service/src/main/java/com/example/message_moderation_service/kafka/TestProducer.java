package com.example.message_moderation_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TestProducer {
    private final KafkaTemplate<String, String> template;

    public TestProducer(KafkaTemplate<String, String> template){
        this.template = template;
    }

    public void send() {
        template.send("test-topic", "hello microservice world!");
    }
}
