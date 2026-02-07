package com.example.message_moderation_service.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "enrichment.http")
public class EnrichmentHttpProperties {
    private int maxConnections = 200;
    private int pendingAcquireMaxCount = 1000;
    private int pendingAcquireTimeoutMs = 2000;

    private int responseTimeoutMs = 3000;
    private int connectTimeoutMs = 1000;
}