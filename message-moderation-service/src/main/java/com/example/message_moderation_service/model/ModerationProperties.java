package com.example.message_moderation_service.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "moderation")
public class ModerationProperties {
    private String zone;
    private String start;
    private String end;

    private List<String> workingHoursCategories;
}
