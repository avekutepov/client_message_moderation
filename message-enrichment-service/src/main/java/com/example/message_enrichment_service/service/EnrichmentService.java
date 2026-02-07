package com.example.message_enrichment_service.service;

import com.example.message_enrichment_service.model.EnrichedDataDTO;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class EnrichmentService {
    private final ReactiveStringRedisTemplate redis;

    public EnrichmentService(ReactiveStringRedisTemplate redis) {
        this.redis = redis;
    }

    public Mono<EnrichedDataDTO> enrichData(String clientId, String category){
        String key = "active:" + clientId + ":" + category;

        return redis.hasKey(key)
                .map(exists -> new EnrichedDataDTO(clientId, category, exists));
    }
}
