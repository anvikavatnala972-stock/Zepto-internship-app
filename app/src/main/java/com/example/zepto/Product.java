package com.example.zepto;
public class Product {

    private String name;
    private int price;
    private int mrp;
    private String quantity;
    private int image;

    public Product(String name, int price, int mrp, String quantity, int image) {
        this.name = name;
        this.price = price;
        this.mrp = mrp;
        this.quantity = quantity;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getMrp() {
        return mrp;
    }

    public String getQuantity() {
        return quantity;
    }

    public int getImageResId() {
        return image;
    }
}
