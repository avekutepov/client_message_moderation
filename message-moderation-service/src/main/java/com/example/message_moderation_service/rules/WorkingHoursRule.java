package com.example.message_moderation_service.rules;

import com.example.message_moderation_service.model.ModerationContext;
import com.example.message_moderation_service.model.ModerationProperties;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

@Component
public class WorkingHoursRule implements ModerationRule {
    private final ZoneId zone;
    private final LocalTime workDayStart;
    private final LocalTime workDayEnd;
    private final List<String> categories;

    public WorkingHoursRule(ModerationProperties properties, List<String> categories) {
        this.zone = ZoneId.of(properties.getZone());
        this.workDayStart = LocalTime.parse(properties.getStart());
        this.workDayEnd = LocalTime.parse(properties.getEnd());
        this.categories = properties.getWorkingHoursCategories();
    }


    @Override
    public Mono<Boolean> isAllowed(ModerationContext context) {
        String category = context.request().category();

        if (categories == null || !categories.contains(category)) {
            return Mono.just(true);
        }

        LocalTime time = context.request()
                .createdAt()
                .atZone(zone)
                .toLocalTime();

        return Mono.just(!time.isBefore(workDayStart) && time.isBefore(workDayEnd));
    }
}