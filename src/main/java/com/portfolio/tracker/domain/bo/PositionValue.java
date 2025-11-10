package com.portfolio.tracker.domain.bo;

import java.math.BigDecimal;

public class PositionValue {

    private final Position position;
    // market price
    private final BigDecimal price;
    // market value
    private final BigDecimal value;

    public PositionValue(Position position, BigDecimal price, BigDecimal value) {
        this.position = position;
        this.price = price;
        this.value = value;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Position getPosition() {
        return position;
    }


    @Override
    public String toString() {
        return "PositionValue{" +
                "position=" + position +
                ", price=" + price +
                ", value=" + value +
                '}';
    }
}
