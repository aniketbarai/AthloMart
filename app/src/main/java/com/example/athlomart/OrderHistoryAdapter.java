package com.example.athlomart;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class OrderHistoryAdapter extends RecyclerView.Adapter<OrderHistoryAdapter.ViewHolder> {

    private List<List<Product>> history;

    public OrderHistoryAdapter(List<List<Product>> history) {
        this.history = history;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        List<Product> order = history.get(position);
        
        holder.orderIdText.setText("Order #" + (1000 + position));
        
        String date = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
        holder.orderDateText.setText(date);

        StringBuilder items = new StringBuilder("Items: ");
        int total = 0;
        for (int i = 0; i < order.size(); i++) {
            Product p = order.get(i);
            items.append(p.name).append(" (x").append(p.quantity).append(")");
            if (i < order.size() - 1) items.append(", ");
            total += p.getNumericPrice() * p.quantity;
        }
        
        holder.orderItemsText.setText(items.toString());
        holder.orderTotalText.setText("Total: ₹" + total);
    }

    @Override
    public int getItemCount() {
        return history.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView orderIdText, orderDateText, orderItemsText, orderTotalText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            orderIdText = itemView.findViewById(R.id.orderIdText);
            orderDateText = itemView.findViewById(R.id.orderDateText);
            orderItemsText = itemView.findViewById(R.id.orderItemsText);
            orderTotalText = itemView.findViewById(R.id.orderTotalText);
        }
    }
}