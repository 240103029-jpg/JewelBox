package com.jewelbox.service;

import com.jewelbox.database.JewelryDAO;
import com.jewelbox.factory.*;
import com.jewelbox.model.Jewelry;
import com.jewelbox.model.ShoppingCart;
import com.jewelbox.model.User;
import com.jewelbox.strategy.*;
import java.util.List;

public class ShoppingService {
    private JewelryDAO jewelryDAO;
    private User currentUser;
    private ShoppingCart cart;

    public ShoppingService(User user) {
        this.jewelryDAO = new JewelryDAO();
        this.currentUser = user;
        this.cart = new ShoppingCart(user);
    }

    // Получить все украшения
    public List<Jewelry> getAllJewelry() {
        return jewelryDAO.getAllJewelry();
    }

    // Поиск с фильтрами
    public List<Jewelry> searchJewelry(String material, String type, double maxPrice) {
        return jewelryDAO.searchJewelry(material, type, maxPrice);
    }

    // Создать украшение через фабрику
    public Jewelry createJewelry(String material, String name, String type, double basePrice) {
        JewelryFactory factory = getFactoryByMaterial(material);
        if (factory != null) {
            return factory.createJewelry(name, type, basePrice);
        }
        return null;
    }

    // Получить фабрику по материалу
    private JewelryFactory getFactoryByMaterial(String material) {
        switch (material.toLowerCase()) {
            case "gold":
                return new GoldJewelryFactory();
            case "silver":
                return new SilverJewelryFactory();
            case "platinum":
                return new PlatinumJewelryFactory();
            default:
                return null;
        }
    }

    // Работа с корзиной
    public ShoppingCart getCart() {
        return cart;
    }

    public void addToCart(Jewelry jewelry, int quantity) {
        cart.addItem(jewelry, quantity);
    }

    public void removeFromCart(int jewelryId) {
        cart.removeItem(jewelryId);
    }

    public void updateCartQuantity(int jewelryId, int quantity) {
        cart.updateQuantity(jewelryId, quantity);
    }

    public void clearCart() {
        cart.clear();
    }

    // Применить скидку
    public void applyDiscount(String discountCode) {
        DiscountStrategy strategy = getDiscountStrategy(discountCode);
        if (strategy != null) {
            cart.setDiscountStrategy(strategy);
            System.out.println("Применена скидка: " + strategy.getDescription());
        }
    }

    // Получить стратегию скидки по коду
    private DiscountStrategy getDiscountStrategy(String code) {
        switch (code.toUpperCase()) {
            case "SEASON15":
                return new SeasonalDiscount();
            case "BULK20":
                return new BulkDiscount();
            case "VIP25":
                if (currentUser.isVIP()) {
                    return new VIPDiscount();
                }
                System.out.println("Только для VIP клиентов!");
                return null;
            default:
                return new NoDiscount();
        }
    }

    // Оформить заказ
    public boolean checkout(String shippingAddress, String paymentMethod) {
        if (cart.getItems().isEmpty()) {
            System.out.println("Корзина пуста!");
            return false;
        }

        // Проверяем наличие товаров
        for (ShoppingCart.CartItem item : cart.getItems()) {
            if (!jewelryDAO.updateStock(item.getJewelry().getId(), item.getQuantity())) {
                System.out.println("Недостаточно товара: " + item.getJewelry().getName());
                return false;
            }
        }

        // Обновляем общую сумму потраченную пользователем
        currentUser.addPurchase(cart.getTotal());

        System.out.println("Заказ оформлен успешно!");
        System.out.println("Сумма: $" + cart.getTotal());
        System.out.println("Адрес доставки: " + shippingAddress);

        // Очищаем корзину после успешного оформления
        cart.clear();

        return true;
    }

    // Получить текущего пользователя
    public User getCurrentUser() {
        return currentUser;
    }
}