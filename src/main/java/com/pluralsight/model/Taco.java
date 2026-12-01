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
        BigDecimal price;

        switch (size.toLowerCase()) {
            case "3 tacos":
                price = new BigDecimal("9.00");
                break;
            case "burrito":
                price = new BigDecimal("8.50");
                break;
            case "single":
            default:
                price = new BigDecimal("3.50");
                break;
        }

        if (coveredInSalsaAndQueso) {
            price = price.add(new BigDecimal("1.00"));
        }

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
