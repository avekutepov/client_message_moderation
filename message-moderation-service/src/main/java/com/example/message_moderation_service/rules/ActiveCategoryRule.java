package com.example.message_moderation_service.rules;

import com.example.message_moderation_service.model.ModerationContext;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ActiveCategoryRule implements ModerationRule{

    @Override
    public Mono<Boolean> isAllowed(ModerationContext context) {
        boolean allowed = !context.enriched().hasActiveSameCategoryRequest();
        return Mono.just(allowed);
    }
}
