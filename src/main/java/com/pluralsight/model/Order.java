package com.pluralsight.model;

import com.pluralsight.tacoshop.MenuItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private LocalDateTime orderTime;
    private List<MenuItem> items;

    public Order() {
        this.orderTime = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public List<MenuItem> getItems() {
        return items;
    }
}
