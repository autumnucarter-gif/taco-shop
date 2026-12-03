package com.pluralsight.model;

import com.pluralsight.tacoshop.MenuItem;

import java.math.BigDecimal;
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
    public void addItems(MenuItem item) {
        items.add(item);
    }
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
