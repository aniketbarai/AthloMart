package com.example.athlomart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment implements CartAdapter.OnCartChangeListener {

    RecyclerView recyclerView;
    TextView totalPrice;
    CartAdapter adapter;
    List<Product> cartList;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_cart_fragment, container, false);

        recyclerView = view.findViewById(R.id.cartRecycler);
        totalPrice = view.findViewById(R.id.totalPrice);
        
        view.findViewById(R.id.checkoutBtn).setOnClickListener(v -> {
            if (cartList != null && !cartList.isEmpty()) {
                
                // 1. Generate Summary
                StringBuilder summary = new StringBuilder();
                summary.append("Items Ordered:\n");
                for (Product p : cartList) {
                    summary.append("- ").append(p.name).append(" (x").append(p.quantity).append(")\n");
                }
                summary.append("\nTotal Amount: ").append(totalPrice.getText().toString());
                summary.append("\nPayment: Cash on Delivery");

                // 2. Perform Checkout (Clear cart and record history)
                CartManager.getInstance().checkout();
                
                // 3. Navigate to Success Screen
                if (getParentFragmentManager() != null) {
                    getParentFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, new OrderSuccessFragment(summary.toString()))
                            .addToBackStack(null)
                            .commit();
                }
                
                // 4. Update Badge
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).updateCartBadge();
                }
                
            } else {
                Toast.makeText(getContext(), "Your cart is empty!", Toast.LENGTH_SHORT).show();
            }
        });

        cartList = CartManager.getInstance().getCartList();
        
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CartAdapter(getContext(), cartList, this);
        recyclerView.setAdapter(adapter);

        updateTotal();

        return view;
    }

    private void updateTotal() {
        totalPrice.setText("₹" + CartManager.getInstance().getTotalPrice());
    }

    @Override
    public void onCartChanged() {
        updateTotal();
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).updateCartBadge();
        }
    }
}