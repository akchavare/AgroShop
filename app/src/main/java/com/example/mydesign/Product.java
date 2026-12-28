package com.example.mydesign;

public class Product {
    private String id;
    private String image;
    private String name;
    private String price; // Price stored as String, converted in getTotalPrice()
    private String description;
    private int quantity;

    // Default constructor required for Firebase
    public Product() {
    }

    // Constructor with essential fields
    public Product(String image, String name, String price, String description) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.description = description;
        this.quantity = 0; // Default quantity
    }

    // Full constructor (if you want to pass all fields, including ID and quantity)
    public Product(String id, String image, String name, String price, String description, int quantity) {
        this.id = id;
        this.image = image;
        this.name = name;
        this.price = price;
        this.description = description;
        this.quantity = quantity;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Additional methods for Cart functionality
    public String getProductName() {
        return name; // Returns product name
    }

    public String getImageUrl() {
        return image; // Returns product image URL
    }

    public double getTotalPrice() {
        try {
            return Double.parseDouble(price) * quantity; // Calculates total price
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0.0; // Default to 0 if price is invalid
        }
    }
}