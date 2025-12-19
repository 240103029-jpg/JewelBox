package com.jewelbox.strategy;

public class VIPDiscount implements DiscountStrategy {
    private static final double DISCOUNT_RATE = 0.25; // 25% скидка

    @Override
    public double applyDiscount(double originalPrice, int quantity) {
        return originalPrice * (1 - DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "VIP скидка 25% для постоянных клиентов";
    }

    @Override
    public String getCode() {
        return "VIP25";
    }
}