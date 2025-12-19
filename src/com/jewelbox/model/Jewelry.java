package com.jewelbox.model;

public class Jewelry {
    private int id;
    private String name;
    private String type; // ring, necklace, earrings, bracelet
    private String material; // gold, silver, platinum
    private double price;
    private String description;
    private String imagePath;
    private int stockQuantity;

    // Конструкторы
    public Jewelry() {}

    public Jewelry(int id, String name, String type, String material, double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.material = material;
        this.price = price;
        this.stockQuantity = 10; // по умолчанию
    }

    // Полный конструктор
    public Jewelry(int id, String name, String type, String material,
                   double price, String description, String imagePath, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.material = material;
        this.price = price;
        this.description = description;
        this.imagePath = imagePath;
        this.stockQuantity = stockQuantity;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    // Метод для отображения
    public String getDisplayName() {
        return material + " " + name + " (" + type + ")";
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f", getDisplayName(), price);
    }
}