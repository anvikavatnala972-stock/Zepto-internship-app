package com.example.zepto;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import de.hdodenhof.circleimageview.CircleImageView;

import java.util.ArrayList;
import java.util.List;

public class ProductPage extends AppCompatActivity {

    private EditText searchBar;
    private CircleImageView profileIcon;
    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private List<Product> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_page);

        recyclerView = findViewById(R.id.recyclerview);
        searchBar = findViewById(R.id.search_bar);
        profileIcon = findViewById(R.id.profile);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        productList = new ArrayList<>();
        filteredList = new ArrayList<>();
        productAdapter = new ProductAdapter(this, filteredList);
        recyclerView.setAdapter(productAdapter);

        // ✅ Load products then filter
        loadProductsFromDatabase();

        // Search
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        if (profileIcon != null) {
            profileIcon.setOnClickListener(v ->
                    startActivity(new Intent(ProductPage.this, SettingsActivity.class)));
        }

        if (bottomNav != null) {
            bottomNav.setOnNavigationItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_cart) {
                    startActivity(new Intent(ProductPage.this, CartActivity.class));
                    return true;
                } else if (id == R.id.nav_zepto) {
                    startActivity(new Intent(ProductPage.this, OrdersActivity.class));
                    return true;
                } else if (id == R.id.nav_categories) {
                    startActivity(new Intent(ProductPage.this, CategoryActivity.class));
                    return true;
                } else if (id == R.id.nav_apparel) {
                    startActivity(new Intent(ProductPage.this, Apparel.class));
                    return true;
                } else if (id == R.id.nav_back) {
                    finish();
                    return true;
                }
                return false;
            });
        }
    }

    private void loadProductsFromDatabase() {
        new Thread(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            List<Product> dbItems = db.productDao().getAllProducts();

            runOnUiThread(() -> {
                if (dbItems != null && !dbItems.isEmpty()) {
                    productList.clear();
                    productList.addAll(dbItems);

                    // ✅ Filter AFTER data is loaded
                    String selectedCategory = getIntent().getStringExtra("category_name");
                    if (selectedCategory != null && !selectedCategory.isEmpty()) {
                        filterFromCategory(selectedCategory);
                    } else {
                        filteredList.clear();
                        filteredList.addAll(productList);
                        productAdapter.notifyDataSetChanged();
                    }
                }

                if (!isInternetAvailable()) {
                    Toast.makeText(ProductPage.this,
                            "⚠️ You are offline. Showing cached products.",
                            Toast.LENGTH_LONG).show();
                }
            });
        }).start();
    }

    private boolean isInternetAvailable() {
        ConnectivityManager cm = (ConnectivityManager)
                getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
    }

    private void filter(String text) {
        filteredList.clear();
        for (Product item : productList) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        productAdapter.notifyDataSetChanged();
    }

    private void filterFromCategory(String category) {
        filteredList.clear();
        for (Product item : productList) {
            if (item.getCategory() != null &&
                    item.getCategory().equalsIgnoreCase(category)) {
                filteredList.add(item);
            }
        }
        productAdapter.notifyDataSetChanged();
    }
}