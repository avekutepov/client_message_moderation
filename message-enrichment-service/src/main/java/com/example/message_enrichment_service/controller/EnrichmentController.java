package com.example.message_enrichment_service.controller;

import com.example.message_enrichment_service.model.EnrichedDataDTO;
import com.example.message_enrichment_service.service.EnrichmentService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/enrich-data")
public class EnrichmentController {
    private final EnrichmentService service;

    public EnrichmentController(EnrichmentService service) {
        this.service = service;
    }

    @GetMapping("/{clientId}")
    public Mono<EnrichedDataDTO> enrich(
            @PathVariable String clientId,
            @RequestParam String category
    ) {
        return service.enrichData(clientId, category);
    }
}

