package com.pluralsight.tacoshop;

import java.math.BigDecimal;

public interface MenuItem {
    BigDecimal getPrice();
    String getDescription();
}
