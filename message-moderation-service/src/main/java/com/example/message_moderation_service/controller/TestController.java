package com.example.message_moderation_service.controller;

import com.example.message_moderation_service.kafka.TestProducer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class TestController {
    private final TestProducer producer;

    public TestController(TestProducer producer){
        this.producer = producer;
    }

    @GetMapping("/send")
    public Mono<Void> send(){
        producer.send();
        return Mono.empty();
    }
}
