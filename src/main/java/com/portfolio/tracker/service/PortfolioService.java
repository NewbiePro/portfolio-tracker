package com.portfolio.tracker.service;

import java.math.BigDecimal;
import java.util.Map;

public interface PortfolioService {
    void calculatePortfolio(Map<String, BigDecimal> marketData);
}
