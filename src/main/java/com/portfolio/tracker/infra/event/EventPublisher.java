package com.portfolio.tracker.infra.event;

public interface EventPublisher<T> {
    void register(EventSubscriber<T> subscriber);

    void unregister(EventSubscriber<T> subscriber);

    void publish(T event);
}
