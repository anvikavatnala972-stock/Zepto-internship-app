package com.example.zepto;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        RecyclerView recyclerView = findViewById(R.id.recyclerOrders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Dummy orders (for internship task)
        List<Order> ordersList = new ArrayList<>();
        ordersList.add(new Order("Milk", 50,"Delivered"));
        ordersList.add(new Order("Bread", 40,"Shipped"));
        ordersList.add(new Order("Eggs", 120,"Out for Delivery"));

        OrderAdapter adapter = new OrderAdapter(ordersList);
        recyclerView.setAdapter(adapter);
    }
}
