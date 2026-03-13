package com.example.athlomart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    Context context;
    List<Product> cartList;
    OnCartChangeListener listener;

    public interface OnCartChangeListener {
        void onCartChanged();
    }

    public CartAdapter(Context context, List<Product> cartList, OnCartChangeListener listener) {
        this.context = context;
        this.cartList = cartList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = cartList.get(position);

        holder.image.setImageResource(product.image);
        holder.name.setText(product.name);
        holder.price.setText("₹" + (product.getNumericPrice() * product.quantity));
        holder.quantity.setText(String.valueOf(product.quantity));

        holder.deleteBtn.setOnClickListener(v -> {
            CartManager.getInstance().removeProduct(position);
            notifyDataSetChanged();
            if (listener != null) listener.onCartChanged();
        });

        holder.plusBtn.setOnClickListener(v -> {
            product.quantity++;
            CartManager.getInstance().updateQuantity();
            notifyItemChanged(position);
            if (listener != null) listener.onCartChanged();
        });

        holder.minusBtn.setOnClickListener(v -> {
            if (product.quantity > 1) {
                product.quantity--;
                CartManager.getInstance().updateQuantity();
                notifyItemChanged(position);
                if (listener != null) listener.onCartChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image, plusBtn, minusBtn, deleteBtn;
        TextView name, price, quantity;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.cartProductImage);
            name = itemView.findViewById(R.id.cartProductName);
            price = itemView.findViewById(R.id.cartProductPrice);
            quantity = itemView.findViewById(R.id.cartQuantity);
            plusBtn = itemView.findViewById(R.id.plusBtn);
            minusBtn = itemView.findViewById(R.id.minusBtn);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }
}