package com.example.zepto;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private OrderAdapter orderAdapter;
    private List<Order> orderList;
    private ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        recyclerView = findViewById(R.id.recyclerOrders);
        btnBack = findViewById(R.id.btn_back_orders);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        orderList = OrderManager.getInstance().getOrderHistory();
        orderAdapter = new OrderAdapter(orderList);
        recyclerView.setAdapter(orderAdapter);


        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        simulateTrackingForAll();
    }

    private void simulateTrackingForAll() {
        if (orderList == null || orderList.isEmpty()) return;

        final Handler handler = new Handler();

        handler.postDelayed(() -> {
            updateAllOrdersStatus("Packing your items...");
        }, 5000);

        handler.postDelayed(() -> {
            updateAllOrdersStatus("Rider is on the way!");
        }, 12000);

        handler.postDelayed(() -> {
            updateAllOrdersStatus("Delivered ✅");
        }, 20000);
    }

    private void updateAllOrdersStatus(String newStatus) {
        if (orderList != null && !orderList.isEmpty()) {
            for (Order order : orderList) {
                order.setStatus(newStatus);
            }
            orderAdapter.notifyDataSetChanged();
        }
    }
}
