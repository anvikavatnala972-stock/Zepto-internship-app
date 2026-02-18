package com.example.zepto;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class productpage1 extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_page1);

        recyclerView = findViewById(R.id.recyclerView);

        // 2 products per row (LIKE ZEPTO)
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));


        List<Product> productList = new ArrayList<>();

        productList.add(new Product("Fortune Sunflower Oil", 170, 200, "1L", R.drawable.fortune));
        productList.add(new Product("Amul Taaza Milk", 60, 70, "500ml", R.drawable.amul_milk));
        productList.add(new Product("Onion", 40, 50, "1kg", R.drawable.onion));
        productList.add(new Product("Bread", 35, 40, "400g", R.drawable.bread));
        productList.add(new Product("Coconut", 50, 60, "1pc", R.drawable.coconut));
        productList.add(new Product("Amul Butter", 55, 65, "100g", R.drawable.amul_butter));

        ProductAdapter adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);
    }
}
