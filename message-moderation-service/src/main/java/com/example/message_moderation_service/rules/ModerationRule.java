package com.example.message_moderation_service.rules;

import com.example.message_moderation_service.model.ModerationContext;
import reactor.core.publisher.Mono;

public interface ModerationRule {
    Mono<Boolean> isAllowed(ModerationContext context);

    default String getName() {
        return this.getClass().getSimpleName();
    }
}
