package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private TextView totalPriceText;
    private Button checkoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cart_list);
        totalPriceText = findViewById(R.id.total_price);
        checkoutButton = findViewById(R.id.btn_checkout);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Product> cartItems = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter(this, cartItems);
        recyclerView.setAdapter(cartAdapter);

        updateTotalPrice();

        checkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (CartManager.getInstance().getCartItems().isEmpty()) {
                    Toast.makeText(
                            CartActivity.this,
                            "Your cart is empty. Add products to continue.",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                startActivity(new Intent(CartActivity.this, PaymentActivity.class));
            }
        });
    }

    private void updateTotalPrice() {
        double total = 0;

        for (Product product : CartManager.getInstance().getCartItems()) {
            total += product.getPrice();   // directly add int
        }

        totalPriceText.setText("Total : ₹" + total);
    }
}
