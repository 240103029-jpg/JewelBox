package com.jewelbox.strategy;

public class SeasonalDiscount implements DiscountStrategy {
    private static final double DISCOUNT_RATE = 0.15; // 15% скидка

    @Override
    public double applyDiscount(double originalPrice, int quantity) {
        return originalPrice * (1 - DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "Сезонная скидка 15%";
    }

    @Override
    public String getCode() {
        return "SEASON15";
    }
}