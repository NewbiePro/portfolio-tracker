package com.portfolio.tracker.infra.event.marketdata;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.infra.event.EventSubscriber;
import com.portfolio.tracker.service.PortfolioService;

import java.math.BigDecimal;
import java.util.Map;


public class MarketDataSubscriber implements EventSubscriber<Map<String, BigDecimal>> {
    private final ConsoleLogger consoleLogger;
    private final PortfolioService portfolioService;

    public MarketDataSubscriber(ConsoleLogger consoleLogger, PortfolioService portfolioService) {
        this.consoleLogger = consoleLogger;
        this.portfolioService = portfolioService;
    }

    @Override
    public void onEvent(Map<String, BigDecimal> marketData) {
        consoleLogger.debugPrintln("\n[MarketDataSubscriber]");
        consoleLogger.debugPrintln("Subscribing market data: " + marketData);
        portfolioService.calculatePortfolio(marketData);
    }
}
