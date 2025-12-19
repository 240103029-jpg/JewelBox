package com.jewelbox.strategy;

public class BulkDiscount implements DiscountStrategy {
    private static final int MIN_QUANTITY = 3;
    private static final double DISCOUNT_RATE = 0.20; // 20% скидка

    @Override
    public double applyDiscount(double originalPrice, int quantity) {
        if (quantity >= MIN_QUANTITY) {
            return originalPrice * (1 - DISCOUNT_RATE);
        }
        return originalPrice;
    }

    @Override
    public String getDescription() {
        return "Оптовая скидка 20% при покупке 3+ товаров";
    }

    @Override
    public String getCode() {
        return "BULK20";
    }
}