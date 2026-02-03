package com.example.dashboard.model;

import java.time.Instant;

/**
 * Represents deployment information for a service in a specific environment
 * Modern Java 21 record - immutable and concise
 */
public record DeploymentData(
    String version,
    Instant deployedAt,
    String deployedBy,
    HealthStatus health
) {
}
