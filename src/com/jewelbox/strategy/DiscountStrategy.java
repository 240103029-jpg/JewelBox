package com.jewelbox.strategy;

public interface DiscountStrategy {
    double applyDiscount(double originalPrice, int quantity);
    String getDescription();
    String getCode();
}