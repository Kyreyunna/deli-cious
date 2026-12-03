package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class OtherTopping implements Topping{
    private int size;

    @Override
    public BigDecimal addPrice(String topping) {
        return BigDecimal.valueOf( 0);
    }
}
