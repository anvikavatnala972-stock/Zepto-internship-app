package com.example.zepto;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context mContext;
    private List<Product> mProductList;

    public ProductAdapter(Context context, List<Product> productList) {
        this.mContext = context;
        this.mProductList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(mContext).inflate(R.layout.product_item, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = mProductList.get(position);

        holder.tvProductName.setText(product.getName());
        holder.tvQuantity.setText(product.getQuantity());
        holder.tvProductPrice.setText("₹" + product.getPrice());
        holder.tvProductMrp.setText("₹" + product.getMrp());
        holder.imageView.setImageResource(product.getImage());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, ProductDetailsActivity.class);
            intent.putExtra("product_data", product);
            mContext.startActivity(intent);
        });

        //  addToCart offline
        holder.btnAddToCart.setOnClickListener(v -> {
            new Thread(() -> {
                CartItem item = new CartItem(product.getId(), 1);
                AppDatabase.getInstance(mContext).productDao().addToCart(item);
            }).start();

            holder.btnAddToCart.setVisibility(View.GONE);
            holder.cartContainer.setVisibility(View.VISIBLE);
            holder.tvItemCount.setText("1");
        });

        //  Increase/Decrease
        holder.btnIncrease.setOnClickListener(v -> {
            int count = Integer.parseInt(holder.tvItemCount.getText().toString()) + 1;
            holder.tvItemCount.setText(String.valueOf(count));
            new Thread(() -> {
                AppDatabase.getInstance(mContext).productDao().addToCart(new CartItem(product.getId(), count));
            }).start();
        });

        holder.btnDecrease.setOnClickListener(v -> {
            int count = Integer.parseInt(holder.tvItemCount.getText().toString());
            if (count > 1) {
                int newCount = count - 1;
                holder.tvItemCount.setText(String.valueOf(newCount));
                new Thread(() -> {
                    AppDatabase.getInstance(mContext).productDao().addToCart(new CartItem(product.getId(), newCount));
                }).start();
            } else {
                new Thread(() -> {
                    AppDatabase.getInstance(mContext).productDao().removeFromCart(product.getId());
                }).start();
                holder.cartContainer.setVisibility(View.GONE);
                holder.btnAddToCart.setVisibility(View.VISIBLE);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mProductList != null ? mProductList.size() : 0;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductPrice, tvProductMrp, tvQuantity, tvItemCount;
        ImageView imageView;
        Button btnAddToCart;
        View btnIncrease, btnDecrease;
        LinearLayout cartContainer;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.product_name);
            tvProductPrice = itemView.findViewById(R.id.product_price);
            tvProductMrp = itemView.findViewById(R.id.product_mrp);
            tvQuantity = itemView.findViewById(R.id.quantity);
            imageView = itemView.findViewById(R.id.product_image);
            btnAddToCart = itemView.findViewById(R.id.add_to_cart);
            btnIncrease = itemView.findViewById(R.id.btn_increase);
            btnDecrease = itemView.findViewById(R.id.btn_decrease);
            tvItemCount = itemView.findViewById(R.id.item_count);
            cartContainer = itemView.findViewById(R.id.cart_container);
        }
    }
}