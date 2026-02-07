package com.example.message_moderation_service.client;

import com.example.message_moderation_service.model.EnrichedDataDTO;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;


@Component
public class EnrichmentClient {

    private final WebClient webClient;

    public EnrichmentClient(@Qualifier("enrichmentWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<EnrichedDataDTO> getEnrichment(String clientId, String category) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/enrich-data/{clientId}")
                        .queryParam("category", category)
                        .build(clientId))
                .retrieve()
                .bodyToMono(EnrichedDataDTO.class)
                .timeout(Duration.ofSeconds(2))
                .retryWhen(Retry.backoff(3, Duration.ofMillis(200)))
                .onErrorResume(ex -> Mono.just(EnrichedDataDTO.empty(clientId)));
    }
}