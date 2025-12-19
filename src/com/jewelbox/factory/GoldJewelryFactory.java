package com.jewelbox.factory;

import com.jewelbox.model.Jewelry;

public class GoldJewelryFactory implements JewelryFactory {
    private static final double GOLD_MARKUP = 1.5; // 50% наценка
    private static final String MATERIAL = "Gold";

    @Override
    public Jewelry createJewelry(String name, String type, double basePrice) {
        double finalPrice = basePrice * GOLD_MARKUP;
        Jewelry jewelry = new Jewelry();
        jewelry.setName(name);
        jewelry.setType(type);
        jewelry.setMaterial(MATERIAL);
        jewelry.setPrice(finalPrice);
        jewelry.setDescription("Эксклюзивное золотое украшение ручной работы");
        jewelry.setImagePath("/images/jewelry/gold_" + type.toLowerCase() + ".jpg");
        return jewelry;
    }

    @Override
    public String getFactoryDescription() {
        return "Фабрика золотых украшений (премиум качество)";
    }
}