package com.portfolio.tracker.infra.event.marketdata;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.infra.event.EventPublisher;
import com.portfolio.tracker.infra.event.EventSubscriber;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class MarketDataPublisher implements EventPublisher<Map<String, BigDecimal>> {
    private final List<EventSubscriber<Map<String, BigDecimal>>> subscribers = new ArrayList<>();
    private final ConsoleLogger consoleLogger;

    public MarketDataPublisher(ConsoleLogger consoleLogger) {
        this.consoleLogger = consoleLogger;
    }

    @Override
    public void register(EventSubscriber<Map<String, BigDecimal>> subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unregister(EventSubscriber<Map<String, BigDecimal>> subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void publish(Map<String, BigDecimal> marketData) {
        consoleLogger.debugPrintln("\n[MarketDataPublisher]");
         for (EventSubscriber<Map<String, BigDecimal>> subscriber : subscribers){
             consoleLogger.debugPrintln("Publish To Subscriber: " + subscriber.getClass().getSimpleName() + " Market Data: "+ marketData);
             subscriber.onEvent(marketData);
         }
    }
}
