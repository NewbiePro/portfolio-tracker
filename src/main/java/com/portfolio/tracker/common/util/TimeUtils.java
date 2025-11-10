package com.portfolio.tracker.common.util;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

public class TimeUtils {
    private static final long MILLIS_IN_YEAR = 365L * 24 * 60 * 60 * 1000;
    private TimeUtils() {
    }


    // Calculate time to maturity
    public static double getTimeToMaturity (Date maturity) {
        if (maturity == null){
            throw new IllegalArgumentException("maturity cannot be null");
        }
        Instant now = Instant.now();
        Instant maturityInstant = Instant.ofEpochMilli(maturity.getTime());

        if (maturityInstant.isBefore(now) || maturityInstant.equals(now)) {
            throw new IllegalArgumentException("maturity should be after today");
        }

        Duration duration = Duration.between(now, maturityInstant);
        double millisRemaining = duration.toMillis();
        double yearsRemaining = millisRemaining / MILLIS_IN_YEAR;
        return yearsRemaining;
    }
}
