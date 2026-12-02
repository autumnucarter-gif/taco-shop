package com.pluralsight.model;

import com.pluralsight.tacoshop.MenuItem;

import java.math.BigDecimal;

public class Drink implements MenuItem {

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        switch (size.toLowerCase()) {
            case "large":
                return new BigDecimal("3.00");
            case "medium":
                return new BigDecimal("2.50");
            case "small":
            default:
                return new BigDecimal("2.00");
        }
    }

    @Override
    public String getDescription() {
        return size + " " + flavor + "Drink";
    }
}
