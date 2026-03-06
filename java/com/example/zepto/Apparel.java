package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class Apparel extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CategoryAdapter categoryAdapter;
    private List<Category> categoryList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apparel);

        recyclerView = findViewById(R.id.recyclerView);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));

        categoryList = new ArrayList<>();
        categoryList.add(new Category("Men's Topwear", R.drawable.men_top));
        categoryList.add(new Category("Men's Bottomwear", R.drawable.mens_bottom));
        categoryList.add(new Category("Women's Topwear", R.drawable.women_top));
        categoryList.add(new Category("Women's Bottomwear", R.drawable.women_bottom));
        categoryList.add(new Category("Footwear", R.drawable.footwear));
        categoryList.add(new Category("Bags", R.drawable.bags));
        categoryList.add(new Category("Jewellery", R.drawable.jewellery));
        categoryList.add(new Category("Travel", R.drawable.travel));

        categoryAdapter = new CategoryAdapter(this, categoryList);
        recyclerView.setAdapter(categoryAdapter);


        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_back) {
                startActivity(new Intent(Apparel.this, ProductPage.class));
                return true;
            } else if (itemId == R.id.nav_categories) {
                startActivity(new Intent(Apparel.this, CategoryActivity.class));
                return true;
            } else if (itemId == R.id.nav_apparel) {
                startActivity(new Intent(Apparel.this, Apparel.class));
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(new Intent(Apparel.this, CartActivity.class));
                return true;
            } else {
                return false;
            }
        });
    }
}
