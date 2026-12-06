package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Cheese implements Topping{
    //price depends on size of sandwich and amount of cheese(extra) and each cheese has a name

    @Override
    public String getName() {
        return "";
    }

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }
}
