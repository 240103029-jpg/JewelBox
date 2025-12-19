package com.jewelbox.decorator;

import com.jewelbox.model.Jewelry;

public class BasicOrder implements Order {
    private Jewelry jewelry;
    private int quantity;

    public BasicOrder(Jewelry jewelry, int quantity) {
        this.jewelry = jewelry;
        this.quantity = quantity;
    }

    @Override
    public String getDescription() {
        return jewelry.getName() + " x" + quantity;
    }

    @Override
    public double getCost() {
        return jewelry.getPrice() * quantity;
    }

    @Override
    public String getOrderDetails() {
        return String.format("Основной заказ: %s\nКоличество: %d\nБазовая цена: $%.2f",
                jewelry.getDisplayName(), quantity, getCost());
    }

    public Jewelry getJewelry() {
        return jewelry;
    }

    public int getQuantity() {
        return quantity;
    }
}