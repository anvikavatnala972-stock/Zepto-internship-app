package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // ✅ Back button
        View btnBack = findViewById(R.id.btn_back_settings);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // ✅ Your Orders row
        View ordersRow = findViewById(R.id.layout_your_orders);
        if (ordersRow != null) {
            ordersRow.setOnClickListener(v -> {
                startActivity(new Intent(SettingsActivity.this, OrdersActivity.class));
            });
        }

        // ✅ Address row
        View addressRow = findViewById(R.id.address_row);
        if (addressRow != null) {
            addressRow.setOnClickListener(v -> {
                startActivity(new Intent(SettingsActivity.this, AddressActivity.class));
            });
        }
    }
}