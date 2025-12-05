package com.example.dashboard.util;

import java.util.Date;

/**
 * Utility for formatting timestamps as relative time strings
 */
public class TimeFormatter {

    /**
     * Format a date as relative time (e.g., "2 hours ago")
     */
    public static String formatRelativeTime(Date date) {
        if (date == null) {
            return "Unknown";
        }

        long now = System.currentTimeMillis();
        long then = date.getTime();
        long diffMillis = now - then;

        if (diffMillis < 0) {
            return "Just now";
        }

        long seconds = diffMillis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;

        if (seconds < 60) {
            return "Just now";
        } else if (minutes < 60) {
            return minutes + (minutes == 1 ? " minute ago" : " minutes ago");
        } else if (hours < 24) {
            return hours + (hours == 1 ? " hour ago" : " hours ago");
        } else {
            return days + (days == 1 ? " day ago" : " days ago");
        }
    }
}
