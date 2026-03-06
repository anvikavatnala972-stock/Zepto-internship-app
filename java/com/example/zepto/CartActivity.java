package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private TextView tvTotalPrice;
    private List<Product> cartItems = new ArrayList<>();
    private Button btnCheckout;
    private TextView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cart_list);
        tvTotalPrice = findViewById(R.id.total_price);
        btnCheckout = findViewById(R.id.btn_checkout);
        btnBack = findViewById(R.id.btn_back_to_home);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(this, cartItems, this::updateTotalPrice);
        recyclerView.setAdapter(cartAdapter);

        // ✅ Load cart from Room DB
        loadCartFromDatabase();

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnCheckout != null) {
            btnCheckout.setOnClickListener(v -> {
                if (cartItems != null && !cartItems.isEmpty()) {
                    int total = 0;
                    for (Product p : cartItems) total += p.getPrice();
                    Intent intent = new Intent(CartActivity.this, PaymentActivity.class);
                    intent.putExtra("TOTAL_AMOUNT", total);
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void loadCartFromDatabase() {
        new Thread(() -> {
            AppDatabase db = AppDatabase.getInstance(this);

            List<CartItem> cartItemList = db.productDao().getCartItems();
            List<Product> allProducts = db.productDao().getAllProducts();

            // ✅ Match cart items with products
            List<Product> matchedProducts = new ArrayList<>();
            for (CartItem cartItem : cartItemList) {
                for (Product product : allProducts) {
                    if (product.getId() == cartItem.getId()) {
                        matchedProducts.add(product);
                        break;
                    }
                }
            }

            runOnUiThread(() -> {
                cartItems.clear();
                cartItems.addAll(matchedProducts);
                cartAdapter.notifyDataSetChanged();
                updateTotalPrice();
            });
        }).start();
    }

    public void updateTotalPrice() {
        int total = 0;
        if (cartItems != null) {
            for (Product product : cartItems) total += product.getPrice();
        }
        if (tvTotalPrice != null) {
            tvTotalPrice.setText("Total: ₹" + total);
        }
    }
}
