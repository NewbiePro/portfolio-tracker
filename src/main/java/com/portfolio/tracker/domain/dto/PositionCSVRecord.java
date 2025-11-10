package com.portfolio.tracker.domain.dto;

import java.math.BigDecimal;

public class PositionCSVRecord {
    private final String symbol;
    private final BigDecimal qty;


    public PositionCSVRecord(String symbol, BigDecimal qty) {
        this.symbol = symbol;
        this.qty = qty;
    }


    public String getSymbol() {
        return symbol;
    }

    public BigDecimal getQty() {
        return qty;
    }

    @Override
    public String toString() {
        return "PositionBO{" +
                "symbol='" + symbol + '\'' +
                ", qty=" + qty +
                '}';
    }
}
