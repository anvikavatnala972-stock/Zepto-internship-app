package com.example.zepto;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "product_table")
public class Product implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private int price;
    private int mrp;
    private String quantity;
    private int image;
    private String category;

    public Product(String name, int price, int mrp, String quantity, int image, String category) {
        this.name = name;
        this.price = price;
        this.mrp = mrp;
        this.quantity = quantity;
        this.image = image;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getMrp() { return mrp; }
    public String getQuantity() { return quantity; }
    public int getImage() { return image; }
    public String getCategory() { return category; }

    public void setId(int id) { this.id = id; }
    public void setCategory(String category) { this.category = category; }
}