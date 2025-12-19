package com.jewelbox.decorator;

public class EngravingDecorator extends OrderDecorator {
    private static final double ENGRAVING_PRICE = 25.0;
    private String engravingText;

    public EngravingDecorator(Order order, String engravingText) {
        super(order);
        this.engravingText = engravingText;
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Гравировка: \"" + engravingText + "\"";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + ENGRAVING_PRICE;
    }

    @Override
    public String getOrderDetails() {
        return decoratedOrder.getOrderDetails() +
                String.format("\n+ Гравировка (\"%s\"): $%.2f", engravingText, ENGRAVING_PRICE);
    }
}