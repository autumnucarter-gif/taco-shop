package com.pluralsight.tacoshop;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String tacoSize) {
        return BigDecimal.ZERO;
    }
}
