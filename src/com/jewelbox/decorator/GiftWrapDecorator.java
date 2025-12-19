package com.jewelbox.decorator;

public class GiftWrapDecorator extends OrderDecorator {
    private static final double GIFT_WRAP_PRICE = 15.0;
    private String wrapType;

    public GiftWrapDecorator(Order order, String wrapType) {
        super(order);
        this.wrapType = wrapType;
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Подарочная упаковка (" + wrapType + ")";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + GIFT_WRAP_PRICE;
    }

    @Override
    public String getOrderDetails() {
        return decoratedOrder.getOrderDetails() +
                String.format("\n+ Подарочная упаковка (%s): $%.2f", wrapType, GIFT_WRAP_PRICE);
    }
}