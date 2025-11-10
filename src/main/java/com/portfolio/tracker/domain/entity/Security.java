package com.portfolio.tracker.domain.entity;

import java.time.LocalDateTime;

public class Security {
    private Long id;
    private String ticker;
    private String name;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    public void setId(Long id) {
        this.id = id;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public void setUpdatedTime(LocalDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public String getTicker() {
        return ticker;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "{" +
                "ticker='" + ticker + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
