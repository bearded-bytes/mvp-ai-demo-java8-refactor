package com.example.dashboard.util;

/**
 * Utility for calculating version drift warnings
 */
public class DriftCalculator {

    /**
     * Result of drift calculation
     */
    public static class DriftResult {
        public final boolean stagingWarning;
        public final boolean prodWarning;
        public final Integer stagingDrift;
        public final Integer prodDrift;

        public DriftResult(boolean stagingWarning, boolean prodWarning,
                         Integer stagingDrift, Integer prodDrift) {
            this.stagingWarning = stagingWarning;
            this.prodWarning = prodWarning;
            this.stagingDrift = stagingDrift;
            this.prodDrift = prodDrift;
        }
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
