package com.portfolio.tracker.domain.bo;

import com.portfolio.tracker.domain.entity.Security;

import java.math.BigDecimal;

public class Position {
    private final Security security;
    private final BigDecimal qty;

    public Position(Security security, BigDecimal qty) {
        this.security = security;
        this.qty = qty;
    }

    public Security getSecurity() {
        return security;
    }

    public BigDecimal getQty() {
        return qty;
    }

    @Override
    public String toString() {
        return "Position{" +
                "security=" + security +
                ", qty=" + qty +
                '}';
    }
}
