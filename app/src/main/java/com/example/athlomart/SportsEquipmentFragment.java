package com.example.athlomart;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SportsEquipmentFragment extends Fragment {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    ImageView backBtn;
    EditText searchBar;
    List<Product> sportsProducts;

    public SportsEquipmentFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sports_equipment, container, false);

        recyclerView = view.findViewById(R.id.sportsRecycler);
        backBtn = view.findViewById(R.id.backBtn);
        searchBar = view.findViewById(R.id.searchBar);

        backBtn.setOnClickListener(v -> {
            if (getParentFragmentManager() != null) {
                getParentFragmentManager().popBackStack();
            }
        });

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        sportsProducts = new ArrayList<>();
        
        // 10 Sports Products with Market Realistic Prices
        sportsProducts.add(new Product(R.drawable.img_5, "Pro Cricket Bat", "₹14,999", "Sports",
                "Grade 1 English Willow cricket bat. Superior stroke play with a massive sweet spot.", 4.8f));
        
        sportsProducts.add(new Product(R.drawable.img_6, "Tennis Racket Pro", "₹7,499", "Sports",
                "Professional carbon fiber tennis racket. Offers a perfect blend of power and spin.", 4.6f));
        
        sportsProducts.add(new Product(R.drawable.img_7, "Volleyball V5M5000", "₹3,299", "Sports",
                "Official match ball with Flistatec technology for improved flight stability and visibility.", 4.7f));
        
        sportsProducts.add(new Product(R.drawable.img_8, "Field Hockey Stick", "₹2,899", "Sports",
                "Carbon composite hockey stick with a low bow profile. Enhanced control for 3D skills.", 4.0f));
        
        sportsProducts.add(new Product(R.drawable.img_9, "Badminton Racket", "₹2,499", "Sports",
                "Ultra-light graphite frame racket. High tension strings for powerful smashes.", 4.5f));
        
        sportsProducts.add(new Product(R.drawable.img_10, "Skateboard Maple", "₹2,199", "Sports",
                "7-layer Canadian maple deck with high-rebound PU wheels. ABEC-7 precision bearings.", 4.4f));
        
        sportsProducts.add(new Product(R.drawable.img_11, "Table Tennis Set", "₹1,699", "Sports",
                "Includes 4 pro-grade paddles and 8 orange balls. High-elasticity sponge.", 4.3f));
        
        sportsProducts.add(new Product(R.drawable.img_12, "Basketball Size 7", "₹1,499", "Sports",
                "Official size 7 basketball with premium composite cover for excellent grip and control.", 4.2f));
        
        sportsProducts.add(new Product(R.drawable.img_13, "Football Size 5", "₹1,199", "Sports",
                "FIFA quality match ball. Thermal bonded seamless surface for more predictable trajectory.", 3.9f));
        
        sportsProducts.add(new Product(R.drawable.img_14, "Swimming Goggles", "₹999", "Sports",
                "Anti-fog, UV protection goggles with a 180-degree wide view. Leak-proof design.", 4.1f));

        adapter = new ProductAdapter(requireContext(), new ArrayList<>(sportsProducts));
        recyclerView.setAdapter(adapter);

        // Implement Search Functionality
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void filter(String text) {
        List<Product> filteredList = new ArrayList<>();
        for (Product item : sportsProducts) {
            if (item.name.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
    }
}