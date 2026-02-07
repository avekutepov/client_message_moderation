package com.example.message_moderation_service.model;

public record ModerationContext(
        ClientRequestDTO request,
        EnrichedDataDTO enriched
) {
}
