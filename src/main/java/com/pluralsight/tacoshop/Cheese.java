package com.pluralsight.tacoshop;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping{
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String tacoSize) {
        BigDecimal price = BigDecimal.ZERO;

        switch (tacoSize.toLowerCase()) {
            case "3-taco":
                price = new BigDecimal("1.50");
                if (isExtra()) {
                    price = price.add(new BigDecimal("0.60"));
                }
                break;
            case "burrito":
                price = new BigDecimal("2.25");
                if (isExtra()) {
                    price = price.add(new BigDecimal("0.90"));

                }
                break;
            case "single":
                price = new BigDecimal("0.75");
                if (isExtra()){
                    price = price.add(new BigDecimal("0.30"));

                }
                break;
        }
        return price;
    }
}
