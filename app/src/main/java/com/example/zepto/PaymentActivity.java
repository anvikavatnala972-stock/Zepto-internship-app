package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class PaymentActivity extends AppCompatActivity {

    private int totalAmount;
    private TextView tvTotalAmount;
    private List<Product> cartItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        tvTotalAmount = findViewById(R.id.total_amount_textview);
        totalAmount = getIntent().getIntExtra("TOTAL_AMOUNT", 0);
        tvTotalAmount.setText("To Pay : ₹" + totalAmount);

        // Back button
        View btnBack = findViewById(R.id.btn_back_payment);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // ✅ Cash on Delivery
        View btnCod = findViewById(R.id.btn_cod);
        if (btnCod != null) {
            btnCod.setOnClickListener(v -> processPayment("Cash on Delivery"));
        }

        // ✅ Credit/Debit Card
        View btnCard = findViewById(R.id.btn_card);
        if (btnCard != null) {
            btnCard.setOnClickListener(v -> processPayment("Credit/Debit Card"));
        }

        // ✅ Pluxee
        View btnPluxee = findViewById(R.id.btn_pluxee);
        if (btnPluxee != null) {
            btnPluxee.setOnClickListener(v -> processPayment("Pluxee"));
        }

        loadCartFromDatabase();
    }

    private void loadCartFromDatabase() {
        new Thread(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            List<CartItem> cartItemList = db.productDao().getCartItems();
            List<Product> allProducts = db.productDao().getAllProducts();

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
            });
        }).start();
    }

    // ✅ UPI payment methods
    public void payWithGpay(View view) { processPayment("Google Pay"); }
    public void payWithPhonepe(View view) { processPayment("PhonePe"); }
    public void payWithPaytm(View view) { processPayment("Paytm"); }

    private void processPayment(String gateway) {

        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Different message for COD
        if (gateway.equals("Cash on Delivery")) {
            Toast.makeText(this, "Order confirmed with Cash on Delivery! 🚚", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Connecting to " + gateway + "...", Toast.LENGTH_SHORT).show();
        }

        new Handler().postDelayed(() -> {

            // Move cart items to OrderManager
            for (Product p : cartItems) {
                Order newOrder = new Order(p.getName(), p.getPrice(), "Order Placed");
                OrderManager.getInstance().addOrder(newOrder);
            }

            // Clear cart from Room DB
            new Thread(() -> {
                AppDatabase.getInstance(this).productDao().clearCart();
            }).start();

            // Show notification
            NotificationHelper.showOrderPlacedNotification(PaymentActivity.this);

            // Different success message for COD
            if (gateway.equals("Cash on Delivery")) {
                Toast.makeText(this, "Order Placed! Pay on delivery 🎉", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Payment Successful! 🎉", Toast.LENGTH_LONG).show();
            }

            Intent intent = new Intent(PaymentActivity.this, OrdersActivity.class);
            startActivity(intent);
            finish();

        }, 2000);
    }
}
