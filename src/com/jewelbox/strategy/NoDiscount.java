package com.jewelbox.strategy;

public class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double originalPrice, int quantity) {
        return originalPrice; // Без скидки
    }

    @Override
    public String getDescription() {
        return "Без скидки";
    }

    @Override
    public String getCode() {
        return "NO_DISCOUNT";
    }
}