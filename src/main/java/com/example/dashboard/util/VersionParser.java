package com.example.dashboard.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility for parsing and comparing semantic versions
 */
public class VersionParser {

    private static final Pattern SEMVER_PATTERN = Pattern.compile("v?(\\d+)\\.(\\d+)\\.(\\d+)");

    /**
     * Represents a parsed semantic version
     */
    public static class Version {
        public final int major;
        public final int minor;
        public final int patch;

        public Version(int major, int minor, int patch) {
            this.major = major;
            this.minor = minor;
            this.patch = patch;
        }
    }

    /**
     * Parse a version string (e.g., "v2.4.1" or "2.4.1")
     * Returns null if not a valid semantic version
     */
    public static Version parseVersion(String versionString) {
        if (versionString == null) {
            return null;
        }

        Matcher matcher = SEMVER_PATTERN.matcher(versionString);
        if (matcher.find()) {
            int major = Integer.parseInt(matcher.group(1));
            int minor = Integer.parseInt(matcher.group(2));
            int patch = Integer.parseInt(matcher.group(3));
            return new Version(major, minor, patch);
        }

        return null;
    }

    /**
     * Calculate the minor version difference between two versions
     * Returns null if either version cannot be parsed
     */
    public static Integer calculateVersionDrift(String version1, String version2) {
        Version v1 = parseVersion(version1);
        Version v2 = parseVersion(version2);

        if (v1 == null || v2 == null) {
            return null;
        }

        // Calculate difference in minor versions
        int v1Value = v1.major * 100 + v1.minor;
        int v2Value = v2.major * 100 + v2.minor;

        return v1Value - v2Value;
    }
}
