package com.example.dashboard.util;

/**
 * Utility for calculating version drift warnings
 * Modernized with Java 21 record
 */
public final class DriftCalculator {

    private DriftCalculator() {
        // Utility class
    }

    /**
     * Result of drift calculation using Java 21 record
     */
    public record DriftResult(
        boolean stagingWarning,
        boolean prodWarning,
        Integer stagingDrift,
        Integer prodDrift
    ) {
    }

    /**
     * Check if drift warnings should be shown
     * Staging warning: dev is more than 2 minor versions ahead
     * Prod warning: staging is more than 1 minor version ahead
     */
    public static DriftResult shouldShowDriftWarning(String devVersion,
                                                     String stagingVersion,
                                                     String prodVersion) {
        Integer stagingDrift = VersionParser.calculateVersionDrift(devVersion, stagingVersion);
        Integer prodDrift = VersionParser.calculateVersionDrift(stagingVersion, prodVersion);

        boolean stagingWarning = stagingDrift != null && stagingDrift > 2;
        boolean prodWarning = prodDrift != null && prodDrift > 1;

        return new DriftResult(stagingWarning, prodWarning, stagingDrift, prodDrift);
    }
}
