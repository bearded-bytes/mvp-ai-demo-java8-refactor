package com.example.dashboard.util;

import java.time.Duration;
import java.time.Instant;

/**
 * Utility for formatting timestamps as relative time strings
 * Modernized with Java 21 and java.time API
 */
public final class TimeFormatter {

    private TimeFormatter() {
        // Utility class
    }

    /**
     * Format an instant as relative time (e.g., "2 hours ago")
     * Uses modern java.time API and pattern matching
     */
    public static String formatRelativeTime(Instant instant) {
        if (instant == null) {
            return "Unknown";
        }

        Duration duration = Duration.between(instant, Instant.now());

        if (duration.isNegative() || duration.isZero()) {
            return "Just now";
        }

        long seconds = duration.getSeconds();
        long minutes = duration.toMinutes();
        long hours = duration.toHours();
        long days = duration.toDays();

        return switch ((int) Math.min(4, getDurationCategory(seconds, minutes, hours))) {
            case 0 -> "Just now";
            case 1 -> formatUnit(minutes, "minute");
            case 2 -> formatUnit(hours, "hour");
            case 3 -> formatUnit(days, "day");
            default -> "Unknown";
        };
    }

    private static int getDurationCategory(long seconds, long minutes, long hours) {
        if (seconds < 60) return 0;
        if (minutes < 60) return 1;
        if (hours < 24) return 2;
        return 3;
    }

    private static String formatUnit(long value, String unit) {
        return value + (value == 1 ? " " + unit + " ago" : " " + unit + "s ago");
    }
}
