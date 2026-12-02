package com.pluralsight.model;

import com.pluralsight.tacoshop.MenuItem;

import java.math.BigDecimal;

public class ChipsAndSalsa implements MenuItem {
    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("3.50");
    }

    @Override
    public String getDescription() {
        return "Chips & " + salsaType + " Salsa";
    }
}
