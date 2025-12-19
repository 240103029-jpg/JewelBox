package com.jewelbox.decorator;

public class InsuranceDecorator extends OrderDecorator {
    private static final double INSURANCE_PRICE = 50.0;
    private int insuranceYears;

    public InsuranceDecorator(Order order, int insuranceYears) {
        super(order);
        this.insuranceYears = insuranceYears;
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription() + " + Страховка на " + insuranceYears + " год(а)";
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost() + INSURANCE_PRICE;
    }

    @Override
    public String getOrderDetails() {
        return decoratedOrder.getOrderDetails() +
                String.format("\n+ Страховка (%d лет): $%.2f", insuranceYears, INSURANCE_PRICE);
    }
}