package com.pluralsight.model;

import com.pluralsight.tacoshop.MenuItem;
import com.pluralsight.tacoshop.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco implements MenuItem {
    private String shell;
    private String size;
    private List<Topping> toppings;
    private boolean coveredInSalsaAndQueso;

    public Taco(String shell, String size, boolean coveredInSalsaAndQueso) {
        this.shell = shell;
        this.size = size;
        this.coveredInSalsaAndQueso = coveredInSalsaAndQueso;
        this.toppings = new ArrayList<>();
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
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
