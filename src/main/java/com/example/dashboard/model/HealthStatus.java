package com.example.dashboard.model;

/**
 * Health status for a deployed service
 */
public enum HealthStatus {
    HEALTHY("healthy", "Healthy", "green"),
    DEGRADED("degraded", "Degraded", "yellow"),
    DOWN("down", "Down", "red");

    private final String value;
    private final String display;
    private final String colorClass;

    HealthStatus(String value, String display, String colorClass) {
        this.value = value;
        this.display = display;
        this.colorClass = colorClass;
    }

    public String getValue() {
        return value;
    }

    public String getDisplay() {
        return display;
    }

    public String getColorClass() {
        return colorClass;
    }
}
