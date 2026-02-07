package com.example.message_moderation_service.model;

import com.example.message_moderation_service.enums.ModerationStatus;

public record ModerationResultDTO(
        String eventId,
        String clientId,
        ModerationStatus status,
        EnrichedDataDTO enriched
) {
}
