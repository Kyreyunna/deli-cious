package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Cheese implements Topping {
    //price depends on size of sandwich and amount of cheese(extra) and each cheese has a name
    private static final BigDecimal PRICE_4 = new BigDecimal("0.75");
    private static final BigDecimal PRICE_8 = new BigDecimal("1.50");
    private static final BigDecimal PRICE_12 = new BigDecimal("2.25");
    private static final BigDecimal EXTRA_4 = new BigDecimal("0.30");
    private static final BigDecimal EXTRA_8 = new BigDecimal("0.60");
    private static final BigDecimal EXTRA_12 = new BigDecimal("0.90");

    private final String name;
    private final boolean extra;

    public Cheese(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    @Override
    public String getName() {
        if (extra) {
            return "extra " + name;
        }
        return name;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = switch (size) {
            case 4 -> PRICE_4;
            case 8 -> PRICE_8;
            case 12 -> PRICE_12;
            default -> throw new IllegalStateException("Unexpected value: " + size);
        };
        // a switch picks the matching size directly, so there is no chain of if checks.
        if (extra) {
            //add the extra to the price
            price = price.add(switch (size) {
                case 4 -> EXTRA_4;
                case 8 -> EXTRA_8;
                case 12 -> EXTRA_12;

                default -> throw new IllegalStateException("Unexpected value: " + size);
            });

        }
        return price;
    }
}
