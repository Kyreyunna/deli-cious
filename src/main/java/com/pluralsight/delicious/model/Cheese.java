package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Cheese implements Topping{
    private BigDecimal price;
    //price depends on size of sandwich and amount of cheese
    private String type;
    private String amount;
    private String sandwichSize;

    public Cheese(BigDecimal price, String type, String amount, String sandwichSize) {
        this.price = price;
        this.type = type;
        this.amount = amount;
        this.sandwichSize = sandwichSize;
    }

    @Override
    public BigDecimal addPrice(String topping) {
        return price;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getSandwichSize() {
        return sandwichSize;
    }

    public void setSandwichSize(String sandwichSize) {
        this.sandwichSize = sandwichSize;
    }
}
