package com.example.dashboard.model;

import java.time.Instant;
import java.util.List;

/**
 * Root data model for the dashboard
 * Modern Java 21 record - immutable and concise
 */
public record DashboardData(
    List<ServiceData> services,
    Instant updatedAt
) {
}
