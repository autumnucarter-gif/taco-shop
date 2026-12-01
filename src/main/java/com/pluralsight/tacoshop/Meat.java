package com.pluralsight.tacoshop;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String tacoSize) {
        BigDecimal price = BigDecimal.ZERO;
        
        switch (tacoSize.toLowerCase()) {
            case "3-taco":
                price = new BigDecimal("2.00");
                if (isExtra()) {
                    price = price.add(new BigDecimal("1.00"));
                }
                break;
            case "burrito":
                price = new BigDecimal("3.00");
                if (isExtra()) {
                    price = price.add(new BigDecimal("1.50"));

                }
                break;
            case "single":
                price = new BigDecimal("1.00");
                if (isExtra()){
                    price = price.add(new BigDecimal("0.50"));

                }
                break;
        }
        return price;
    }

}
