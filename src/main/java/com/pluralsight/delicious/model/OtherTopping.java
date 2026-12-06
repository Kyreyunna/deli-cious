package com.pluralsight.delicious.model;

import java.math.BigDecimal;
//covers regular toppings, sauces and sides, which are all free.
public class OtherTopping implements Topping{
    private final String name;

    public OtherTopping(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public BigDecimal getPrice(int size) {
        //other toppings are free
        return BigDecimal.ZERO;
    }
}
