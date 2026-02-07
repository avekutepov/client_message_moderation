package com.example.message_moderation_service.model;

import com.example.message_moderation_service.enums.ModerationStatus;

public record ModerationResultDTO(
        String clientId,
        String eventI,
        ModerationStatus status
) {
}
