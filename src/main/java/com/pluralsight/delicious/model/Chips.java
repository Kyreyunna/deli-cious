package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Chips extends Item{
    private String type;
    private static final BigDecimal CHIPS_PRICE = new BigDecimal("1.50");

    public Chips(String type) {
//  the type will vary but the price stays the same
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public BigDecimal getPrice() {
        return CHIPS_PRICE;
    }

    @Override
    public String getDescription() {
        return "Chips: " + type;
    }
}
