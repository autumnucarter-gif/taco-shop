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
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
