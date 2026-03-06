package com.example.zepto;

public class Order {

    private String productName;
    private double price;
    private String status;

    public Order(String productName, double price, String status) {
        this.productName = productName;
        this.price = price;
        this.status = status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

}