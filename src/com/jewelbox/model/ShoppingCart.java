package com.jewelbox.model;

import com.jewelbox.strategy.DiscountStrategy;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;
    private DiscountStrategy discountStrategy;
    private User user;

    public ShoppingCart(User user) {
        this.items = new ArrayList<>();
        this.user = user;
    }

    // Вложенный класс для элемента корзины
    public static class CartItem {
        private Jewelry jewelry;
        private int quantity;

        public CartItem(Jewelry jewelry, int quantity) {
            this.jewelry = jewelry;
            this.quantity = quantity;
        }

        public Jewelry getJewelry() { return jewelry; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getSubtotal() {
            return jewelry.getPrice() * quantity;
        }
    }

    // Методы корзины
    public void addItem(Jewelry jewelry, int quantity) {
        // Проверяем есть ли уже такой товар
        for (CartItem item : items) {
            if (item.getJewelry().getId() == jewelry.getId()) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Если нет - добавляем новый
        items.add(new CartItem(jewelry, quantity));
    }

    public void removeItem(int jewelryId) {
        items.removeIf(item -> item.getJewelry().getId() == jewelryId);
    }

    public void updateQuantity(int jewelryId, int quantity) {
        for (CartItem item : items) {
            if (item.getJewelry().getId() == jewelryId) {
                if (quantity <= 0) {
                    removeItem(jewelryId);
                } else {
                    item.setQuantity(quantity);
                }
                return;
            }
        }
    }

    public void clear() {
        items.clear();
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public int getItemCount() {
        return items.stream().mapToInt(CartItem::getQuantity).sum();
    }

    public double getSubtotal() {
        return items.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public double getTotal() {
        double subtotal = getSubtotal();

        // Применяем скидку если есть
        if (discountStrategy != null) {
            subtotal = discountStrategy.applyDiscount(subtotal, getItemCount());
        }

        return subtotal;
    }

    public double getDiscountAmount() {
        if (discountStrategy == null) return 0;
        return getSubtotal() - getTotal();
    }

    public User getUser() {
        return user;
    }
}