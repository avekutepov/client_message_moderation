package com.example.message_enrichment_service.model;

public record EnrichedDataDTO(
        String clientId,
        String category,
        boolean hasActiveSameCategoryRequest
) {
    public static EnrichedDataDTO empty(String clientId){
        return new EnrichedDataDTO(clientId, "UNKNOWN", false);
    }
}
