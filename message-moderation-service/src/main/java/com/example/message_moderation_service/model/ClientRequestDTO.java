package com.example.message_moderation_service.model;

import java.time.Instant;

public record ClientRequestDTO(
        String clientId,
        String eventId,
        String category,
        Instant createdAt
) {
}
