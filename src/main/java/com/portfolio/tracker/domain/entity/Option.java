package com.portfolio.tracker.domain.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Option extends Security {
    private String underlyingTicker;
    private Integer type;
    private BigDecimal strike;
    private Date maturity;

    public void setUnderlyingTicker(String underlyingTicker) {
        this.underlyingTicker = underlyingTicker;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setStrike(BigDecimal strike) {
        this.strike = strike;
    }

    public void setMaturity(Date maturity) {
        this.maturity = maturity;
    }

    public String getUnderlyingTicker() {
        return underlyingTicker;
    }

    public Integer getType() {
        return type;
    }

    public BigDecimal getStrike() {
        return strike;
    }

    public Date getMaturity() {
        return maturity;
    }

    @Override
    public String toString() {

        return "Option{" +
                "ticker='" + super.getTicker() + '\'' +
                ", name='" + super.getName() + '\'' +
                ", underlyingTicker='" + underlyingTicker + '\'' +
                ", type=" + type +
                ", strike=" + strike +
                ", maturity=" + maturity +
                '}';
    }

}
