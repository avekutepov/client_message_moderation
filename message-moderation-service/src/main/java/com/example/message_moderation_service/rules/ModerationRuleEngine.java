package com.example.message_moderation_service.rules;

import com.example.message_moderation_service.model.ModerationContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@Component
public class ModerationRuleEngine {

    private final List<ModerationRule> rules;

    public ModerationRuleEngine(List<ModerationRule> rules) {
        this.rules = rules;
    }

    public Mono<Boolean> isAllowed(ModerationContext context) {
        return Flux.fromIterable(rules)
                .concatMap(rule -> rule.isAllowed(context)
                        .doOnNext(ok -> {
                            if (!ok) {
                                log.info("Rule rejected: rule={}, eventId={}",
                                        rule.getName(),
                                        context.request().eventId());
                            } else {
                                log.debug("Rule passed: rule={}, eventId={}",
                                        rule.getName(),
                                        context.request().eventId());
                            }
                        })).all(Boolean::booleanValue);
    }
}
