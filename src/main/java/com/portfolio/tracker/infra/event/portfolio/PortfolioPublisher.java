package com.portfolio.tracker.infra.event.portfolio;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.bo.Portfolio;
import com.portfolio.tracker.infra.event.EventPublisher;
import com.portfolio.tracker.infra.event.EventSubscriber;

import java.util.ArrayList;
import java.util.List;


public class PortfolioPublisher implements EventPublisher<Portfolio> {
    private final List<EventSubscriber<Portfolio>> subscribers = new ArrayList<>();
    private final ConsoleLogger consoleLogger;

    public PortfolioPublisher(ConsoleLogger consoleLogger) {
        this.consoleLogger = consoleLogger;
    }

    @Override
    public void register(EventSubscriber<Portfolio> subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unregister(EventSubscriber<Portfolio> subscriber) {
        subscribers.remove(subscriber);
    }
    @Override
    public void publish(Portfolio portfolio) {
        consoleLogger.debugPrintln("\n[PortfolioPublisher]");
        for (EventSubscriber<Portfolio> subscriber : subscribers){
            consoleLogger.debugPrintln("Publishing "+ portfolio +" to subscriber " + subscriber.getClass().getName());
            subscriber.onEvent(portfolio);
        }
    }
}
