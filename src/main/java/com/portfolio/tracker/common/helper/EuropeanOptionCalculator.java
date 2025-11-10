package com.portfolio.tracker.common.helper;

public class EuropeanOptionCalculator {
    // risk free interest rate
    private static final double RISK_FREE_INTERES_RATE = 0.02;

    /**
     * calculate call price
     *
     * @param currentPrice     current price of a stock (S)
     * @param strikePrice     fixed strike price (K)
     * @param timeToMaturity     time to maturity (T)
     * @param sigma stock's price annualized stand deviation (volatility) (𝜎)
     * @return call price
     */
    public static double calculateCall(double currentPrice, double strikePrice, double timeToMaturity, double sigma) {

        double d1 = getD1(currentPrice, strikePrice, timeToMaturity, sigma);
        double d2 = getD2(d1, sigma, timeToMaturity);
        double nD1 = NormalCdfEstimator.approximateCDF(d1);
        double nD2 = NormalCdfEstimator.approximateCDF(d2);
        double callPrice = currentPrice * nD1
                - strikePrice
                * Math.exp(-RISK_FREE_INTERES_RATE * timeToMaturity) * nD2;
        return callPrice;
    }

    /**
     * calculate put price
     *
     * @param currentPrice    current price of a stock (S)
     * @param strikePrice     fixed strike price (K)
     * @param timeToMaturity     time to maturity(T)
     * @param sigma stock's price annualized stand deviation (volatility) (𝜎)
     * @return put price
     */
    public static double calculatePut(double currentPrice, double strikePrice, double timeToMaturity, double sigma){
        double d1 = getD1(currentPrice, strikePrice, timeToMaturity, sigma);
        double d2 = getD2(d1, sigma, timeToMaturity);
        double nD2 = NormalCdfEstimator.approximateCDF(-d2);
        double nD1 = NormalCdfEstimator.approximateCDF(-d1);
        double putPrice = strikePrice * Math.exp(-RISK_FREE_INTERES_RATE * timeToMaturity)
                * nD2
                - currentPrice * nD1;
        return putPrice;
    }


    private static double getD1(double S, double K, double T, double sigma) {
        return (Math.log(S / K) + (RISK_FREE_INTERES_RATE + (sigma * sigma) / 2) * T)
                / (sigma * Math.sqrt(T));
    }

    private static double getD2(double d1, double sigma, double T){
        return d1 - sigma * Math.sqrt(T);
    }


}
