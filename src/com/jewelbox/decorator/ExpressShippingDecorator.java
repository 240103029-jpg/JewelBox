package com.jewelbox.decorator;

public class ExpressShippingDecorator extends OrderDecorator {
    private static final double EXPRESS_SHIPPING_PRICE = 30.0;
    private int deliveryDays;

    public ExpressShippingDecorator(Order order, int deliveryDays) {
        super(order);
        this.deliveryDays = deliveryDays;
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Экспресс доставка (" + deliveryDays + " дней)";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + EXPRESS_SHIPPING_PRICE;
    }

    @Override
    public String getOrderDetails() {
        return decoratedOrder.getOrderDetails() +
                String.format("\n+ Экспресс доставка (%d дней): $%.2f", deliveryDays, EXPRESS_SHIPPING_PRICE);
    }
}