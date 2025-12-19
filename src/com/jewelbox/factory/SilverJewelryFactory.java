package com.jewelbox.factory;

import com.jewelbox.model.Jewelry;

public class SilverJewelryFactory implements JewelryFactory {
    private static final double SILVER_MARKUP = 1.2; // 20% наценка
    private static final String MATERIAL = "Silver";

    @Override
    public Jewelry createJewelry(String name, String type, double basePrice) {
        double finalPrice = basePrice * SILVER_MARKUP;
        Jewelry jewelry = new Jewelry();
        jewelry.setName(name);
        jewelry.setType(type);
        jewelry.setMaterial(MATERIAL);
        jewelry.setPrice(finalPrice);
        jewelry.setDescription("Серебряное украшение с гарантией качества");
        jewelry.setImagePath("/images/jewelry/silver_" + type.toLowerCase() + ".jpg");
        return jewelry;
    }

    @Override
    public String getFactoryDescription() {
        return "Фабрика серебряных украшений (классическое качество)";
    }
}