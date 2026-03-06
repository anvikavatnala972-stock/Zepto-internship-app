package com.example.zepto;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private List<Order> orders;

    public OrderAdapter(List<Order> orders) {
        this.orders = orders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate your custom layout item_order.xml
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);

        holder.tvOrderName.setText(order.getProductName());
        holder.tvOrderPrice.setText("₹" + order.getPrice());
        holder.tvOrderStatus.setText(order.getStatus());


        holder.tvOrderQuantity.setText("Qty: 1");


        if (order.getStatus().equalsIgnoreCase("Delivered")) {
            holder.tvOrderStatus.setTextColor(Color.parseColor("#4CAF50")); // Green
        } else if (order.getStatus().equalsIgnoreCase("Shipped")) {
            holder.tvOrderStatus.setTextColor(Color.parseColor("#2196F3")); // Blue
        } else {
            holder.tvOrderStatus.setTextColor(Color.parseColor("#FF9800")); // Orange
        }
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderName, tvOrderPrice, tvOrderQuantity, tvOrderStatus;

        OrderViewHolder(View itemView) {
            super(itemView);
            tvOrderName = itemView.findViewById(R.id.tvOrderName);
            tvOrderPrice = itemView.findViewById(R.id.tvOrderPrice);
            tvOrderQuantity = itemView.findViewById(R.id.tvOrderQuantity);
            tvOrderStatus = itemView.findViewById(R.id.tvOrderStatus);
        }
    }
}