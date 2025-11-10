package com.portfolio.tracker.common.config;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.infra.event.marketdata.MarketDataPublisher;
import com.portfolio.tracker.infra.event.marketdata.MarketDataSubscriber;
import com.portfolio.tracker.infra.event.portfolio.PortfolioPublisher;
import com.portfolio.tracker.infra.event.portfolio.PortfolioSubscriber;
import com.portfolio.tracker.service.PortfolioService;
import com.portfolio.tracker.service.PrettyPrintService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventConfig {

    @Bean
    public MarketDataSubscriber marketDataSubscriber(ConsoleLogger consoleLogger, PortfolioService portfolioService) {
        return new MarketDataSubscriber(consoleLogger, portfolioService);
    }
    @Bean
    public MarketDataPublisher marketDataPublisher(ConsoleLogger consoleLogger, MarketDataSubscriber marketDataSubscriber) {
        MarketDataPublisher publisher = new MarketDataPublisher(consoleLogger);
        publisher.register(marketDataSubscriber);
        return publisher;
    }

    @Bean
    public PortfolioSubscriber portfolioSubscriber(ConsoleLogger consoleLogger, PrettyPrintService prettyPrintService) {
        return new PortfolioSubscriber(consoleLogger, prettyPrintService);
    }

    @Bean
    public PortfolioPublisher portfolioPublisher(ConsoleLogger consoleLogger, PortfolioSubscriber portfolioSubscriber) {
        PortfolioPublisher publisher = new PortfolioPublisher(consoleLogger);
        publisher.register(portfolioSubscriber);
        return publisher;
    }
}
