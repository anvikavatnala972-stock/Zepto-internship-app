package com.example.zepto;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView, recyclerView1, rvWomen, rvMen, rvJewelry, rvFootwear;
    private List<Category> categoryList, otherCategories, womenList, menList, jewelryList, footwearList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        // Initialize all RecyclerViews
        recyclerView = findViewById(R.id.recyclerview);
        recyclerView1 = findViewById(R.id.recyclerview1);
        rvWomen = findViewById(R.id.recyclerviewWomenClothes);
        rvMen = findViewById(R.id.recyclerviewmenClothes);
        rvJewelry = findViewById(R.id.recyclerviewJewelry);
        rvFootwear = findViewById(R.id.recyclerviewFootwear);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set Grid Layout Managers
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView1.setLayoutManager(new GridLayoutManager(this, 3));
        rvWomen.setLayoutManager(new GridLayoutManager(this, 3));
        rvMen.setLayoutManager(new GridLayoutManager(this, 3));
        rvJewelry.setLayoutManager(new GridLayoutManager(this, 3));
        rvFootwear.setLayoutManager(new GridLayoutManager(this, 3));

        // Groceries and Kitchen
        categoryList = new ArrayList<>();
        categoryList.add(new Category("Fruits & Vegetables", R.drawable.fruit));
        categoryList.add(new Category("Dairy & Eggs", R.drawable.bread));
        categoryList.add(new Category("Atta & Dal", R.drawable.ata));

        // Snacks and Drinks
        otherCategories = new ArrayList<>();
        otherCategories.add(new Category("Tea & Coffee", R.drawable.tea));
        otherCategories.add(new Category("Snacks", R.drawable.snacks));
        otherCategories.add(new Category("Frozen Food", R.drawable.frozen));

        // Women's Clothes
        womenList = new ArrayList<>();
        womenList.add(new Category("Tops", R.drawable.women_top));
        womenList.add(new Category("Bottoms", R.drawable.women_bottom));

        // Men's Clothes
        menList = new ArrayList<>();
        menList.add(new Category("Shirts", R.drawable.men_top));
        menList.add(new Category("Trousers", R.drawable.mens_bottom));

        // Jewelry
        jewelryList = new ArrayList<>();
        jewelryList.add(new Category("Necklace", R.drawable.dryfruit));
        jewelryList.add(new Category("Rings", R.drawable.dryfruit));

        // Footwear
        footwearList = new ArrayList<>();
        footwearList.add(new Category("Sneakers", R.drawable.footwear));
        footwearList.add(new Category("Heels", R.drawable.footwear));

        // Set all Adapters
        recyclerView.setAdapter(new CategoryAdapter(this, categoryList));
        recyclerView1.setAdapter(new CategoryAdapter(this, otherCategories));
        rvWomen.setAdapter(new CategoryAdapter(this, womenList));
        rvMen.setAdapter(new CategoryAdapter(this, menList));
        rvJewelry.setAdapter(new CategoryAdapter(this, jewelryList));
        rvFootwear.setAdapter(new CategoryAdapter(this, footwearList));


        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_back) {
                startActivity(new Intent(CategoryActivity.this, ProductPage.class));
                return true;
            } else if (itemId == R.id.nav_categories) {
                return true; // Already here
            } else if (itemId == R.id.nav_apparel) {
                startActivity(new Intent(CategoryActivity.this, Apparel.class));
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(new Intent(CategoryActivity.this, CartActivity.class));
                return true;
            }
            return false;
        });
    }
}
