package com.example.zepto;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        askNotificationPermission();
        initializeOfflineDatabase();
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                        101);
            }
        }
    }

    private void initializeOfflineDatabase() {
        AppDatabase db = AppDatabase.getInstance(this);
        db.productDao().deleteAllProducts();
        List<Product> productList = new ArrayList<>();

        // Fruits & Vegetables
        productList.add(new Product("Onion", 83, 111, "1 kg", R.drawable.onion, "Fruits & Vegetables"));
        productList.add(new Product("Coconut", 89, 115, "1 pc", R.drawable.coconut, "Fruits & Vegetables"));
        productList.add(new Product("Coriander", 20, 30, "100 g", R.drawable.corianderc, "Fruits & Vegetables"));
        productList.add(new Product("Fresh Fruits", 150, 200, "1 kg", R.drawable.fruit, "Fruits & Vegetables"));

        // Dairy & Eggs
        productList.add(new Product("Amul Taaza Milk", 28, 30, "500 ml", R.drawable.amul_milk, "Dairy & Eggs"));
        productList.add(new Product("Amul Butter", 55, 60, "100 g", R.drawable.amul_butter, "Dairy & Eggs"));
        productList.add(new Product("Fresh Bread", 40, 45, "1 pkt", R.drawable.bread, "Dairy & Eggs"));

        // Atta & Dal
        productList.add(new Product("Fortune Sunflower Oil", 156, 190, "1 L", R.drawable.fortune, "Atta & Dal"));
        productList.add(new Product("Ashirvaad Atta", 340, 400, "5 kg", R.drawable.ata, "Atta & Dal"));

        // Tea & Coffee
        productList.add(new Product("Tea Powder", 120, 150, "250 g", R.drawable.tea, "Tea & Coffee"));

        // Snacks
        productList.add(new Product("Maggi Noodles", 14, 16, "70 g", R.drawable.maggie, "Snacks"));
        productList.add(new Product("Mixed Snacks", 50, 60, "1 pkt", R.drawable.snacks, "Snacks"));
        productList.add(new Product("Dry Fruits", 450, 600, "500 g", R.drawable.dryfruit, "Snacks"));

        // Frozen Food
        productList.add(new Product("Ice Cream", 180, 220, "700 ml", R.drawable.icecream, "Frozen Food"));
        productList.add(new Product("Frozen Peas", 90, 110, "500 g", R.drawable.frozen, "Frozen Food"));

        // Shirts
        productList.add(new Product("Men's Top", 499, 999, "M/L/XL", R.drawable.men_top, "Shirts"));

        // Trousers
        productList.add(new Product("Men's Bottom", 799, 1499, "32/34/36", R.drawable.mens_bottom, "Trousers"));

        // Tops
        productList.add(new Product("Women's Top", 599, 1299, "S/M/L", R.drawable.women_top, "Tops"));
        productList.add(new Product("Travel Bag", 3500, 7000, "Large", R.drawable.travel, "Tops"));

        // Bottoms
        productList.add(new Product("Women's Bottom", 699, 1399, "28/30/32", R.drawable.women_bottom, "Bottoms"));

        // Sneakers
        productList.add(new Product("Footwear", 899, 1999, "6-10", R.drawable.footwear, "Sneakers"));

        // Necklace
        productList.add(new Product("Jewellery Set", 2500, 5000, "1 set", R.drawable.jewellery, "Necklace"));

        for (Product p : productList) {
            db.productDao().insertProduct(p);
        }
    }

    public void continueClicked(View v) {
        Intent intent = new Intent(this, ProductPage.class);
        startActivity(intent);
    }
}