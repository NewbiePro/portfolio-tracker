package com.portfolio.tracker.common.helper;

import java.util.Random;

public class NormalCdfEstimator {

    private static int SAMPLE_SIZE = 1_000_000;
    public static double approximateCDF(double x) {
        Random random = new Random();
        int count = 0;
        for (int i = 0; i < SAMPLE_SIZE; i++) {
            double value = random.nextGaussian();
            if (value < x) {
                count++;
            }
        }
        return count / (double) SAMPLE_SIZE;
    }
}
