package com.portfolio.tracker.common.enums;

import java.math.BigDecimal;

public enum SimulatedStaticStockParams {
    AAPL("AAPL", new BigDecimal("268.00"), new BigDecimal("0.20"), new BigDecimal("0.10")),
    TELSA("TELSA", new BigDecimal("440.00"), new BigDecimal("0.40"), new BigDecimal("0.30")),
    MSFT("MSFT", new BigDecimal("330.00"), new BigDecimal("0.15"), new BigDecimal("0.25")),
    GOOGL("GOOGL", new BigDecimal("420.00"), new BigDecimal("0.12"), new BigDecimal("0.20")),
    AMZN("AMZN", new BigDecimal("244.00"), new BigDecimal("0.18"), new BigDecimal("0.22"));

    private final String ticker;
    private final BigDecimal initialPrice;

    // expected return on the stock, 0~1 (μ)
    private final BigDecimal mu;
    // sigma : annualized standard deviation of the stock, 0~1 (𝜎)
    private final BigDecimal sigma;

    SimulatedStaticStockParams(String ticker, BigDecimal initialPrice, BigDecimal mu, BigDecimal sigma) {
        this.ticker = ticker;
        this.initialPrice = initialPrice;
        this.mu = mu;
        this.sigma = sigma;
    }

    public String getTicker() {
        return ticker;
    }

    public BigDecimal getInitialPrice() {
        return initialPrice;
    }

    public BigDecimal getMu() {
        return mu;
    }

    public BigDecimal getSigma() {
        return sigma;
    }
}
