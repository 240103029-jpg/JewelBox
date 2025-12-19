package com.jewelbox.factory;

import com.jewelbox.model.Jewelry;

public interface JewelryFactory {
    Jewelry createJewelry(String name, String type, double basePrice);
    String getFactoryDescription();
}