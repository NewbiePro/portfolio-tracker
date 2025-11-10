package com.portfolio.tracker.domain.bo;

import java.math.BigDecimal;
import java.util.List;

public class Portfolio {
    private List<PositionValue> positionValues;
    private BigDecimal nav;


    public Portfolio(List<PositionValue> positionValues, BigDecimal nav) {
        this.positionValues = positionValues;
        this.nav = nav;
    }

    public List<PositionValue> getPositionValues() {
        return positionValues;
    }

    public BigDecimal getNav() {
        return nav;
    }


    @Override
    public String toString() {
        return "Portfolio{" +
                "positions=" + positionValues +
                ", nav=" + nav +
                '}';
    }
}
