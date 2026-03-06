package com.example.zepto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {

    private Product product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products_datails);

        // Initialize Views
        ImageView btnBack = findViewById(R.id.btn_back);
        ImageView imgProduct = findViewById(R.id.detail_image);
        TextView tvName = findViewById(R.id.detail_name);
        TextView tvPrice = findViewById(R.id.detail_price);
        TextView tvDesc = findViewById(R.id.detail_description);
        Button btnAddCart = findViewById(R.id.btn_add_to_cart);

        // Receive Product object
        product = (Product) getIntent().getSerializableExtra("product_data");

        // Set Data to UI
        if (product != null) {
            tvName.setText(product.getName());
            tvPrice.setText("₹" + product.getPrice());
            imgProduct.setImageResource(product.getImage());
            tvDesc.setText(
                    "Fresh " + product.getName() +
                            " (" + product.getQuantity() + ")" +
                            " delivered to your doorstep in minutes. " +
                            "Best quality guaranteed."
            );
        }


        btnBack.setOnClickListener(v -> finish());


        btnAddCart.setOnClickListener(v -> {
            if (product != null) {
                new Thread(() -> {
                    CartItem item = new CartItem(product.getId(), 1);
                    AppDatabase.getInstance(this).productDao().addToCart(item);

                    runOnUiThread(() -> {
                        Toast.makeText(
                                ProductDetailsActivity.this,
                                product.getName() + " added to cart! 🛒",
                                Toast.LENGTH_SHORT
                        ).show();
                    });
                }).start();
            } else {
                Toast.makeText(this,
                        "Error: Product not found",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
