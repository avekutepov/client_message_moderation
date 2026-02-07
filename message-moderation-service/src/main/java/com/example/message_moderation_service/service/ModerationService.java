package com.example.message_moderation_service.service;

import com.example.message_moderation_service.enums.ModerationStatus;
import com.example.message_moderation_service.kafka.ModerationProducer;
import com.example.message_moderation_service.model.ClientRequestDTO;
import com.example.message_moderation_service.model.ModerationResultDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class ModerationService {
    private final ModerationProducer producer;

    public ModerationService(ModerationProducer producer){
        this.producer = producer;
    }

    public Mono<Void> processEvent(ClientRequestDTO request){
        ModerationResultDTO result = new ModerationResultDTO(
                request.eventId(),
                request.clientId(),
                ModerationStatus.PASSED);
        producer.send(result);
        return Mono.empty();
    }
}
