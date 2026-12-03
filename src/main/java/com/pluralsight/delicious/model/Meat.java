package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Meat implements Topping{
    private String type;
    private BigDecimal price;
    private String amount;
    private int sandwichSize;

    public Meat(String type, BigDecimal price, String amount, int sandwichSize) {
        this.type = type;
        this.price = price;
        this.amount = amount;
        this.sandwichSize = sandwichSize;
    }

    @Override
    public BigDecimal addPrice(String topping) {

        return price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public int getSandwichSize() {
        return sandwichSize;
    }

    public void setSandwichSize(int sandwichSize) {
        this.sandwichSize = sandwichSize;
    }
}
