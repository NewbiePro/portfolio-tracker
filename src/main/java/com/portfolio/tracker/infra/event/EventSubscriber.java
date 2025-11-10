package com.portfolio.tracker.infra.event;

public interface EventSubscriber<T> {
    void onEvent(T event);
}
