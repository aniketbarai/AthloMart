package com.example.athlomart;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    EditText searchEditText;
    List<Product> allProducts;

    public SearchFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        recyclerView = view.findViewById(R.id.searchRecyclerView);
        searchEditText = view.findViewById(R.id.searchEditText);

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        allProducts = new ArrayList<>();
        populateProducts();

        adapter = new ProductAdapter(requireContext(), new ArrayList<>(allProducts));
        recyclerView.setAdapter(adapter);

        searchEditText.addTextChangedListener(new TextWatcher() {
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

    private void populateProducts() {
        // Gym Products
        allProducts.add(new Product(R.drawable.img_15, "Adjustable Dumbbells", "₹4,999", "Gym", "Premium adjustable dumbbells.", 4.9f));
        allProducts.add(new Product(R.drawable.img_16, "Home Gym Bench", "₹3,499", "Gym", "Heavy-duty adjustable bench.", 4.3f));
        allProducts.add(new Product(R.drawable.img_17, "Resistance Band Set", "₹899", "Gym", "Set of 5 premium bands.", 4.1f));
        allProducts.add(new Product(R.drawable.img_18, "Boxing Punching Bag", "₹2,299", "Gym", "Professional 4ft punching bag.", 4.7f));
        allProducts.add(new Product(R.drawable.img_19, "Ab Roller Wheel", "₹499", "Gym", "Core stability trainer.", 3.8f));
        allProducts.add(new Product(R.drawable.img_20, "Power Squat Rack", "₹12,499", "Gym", "Industrial grade steel squat rack.", 4.8f));
        allProducts.add(new Product(R.drawable.img_21, "Kettlebell 16KG", "₹1,899", "Gym", "Solid cast iron kettlebell.", 4.5f));
        allProducts.add(new Product(R.drawable.img_22, "Push Up Board", "₹799", "Gym", "9-in-1 push up system.", 4.2f));
        allProducts.add(new Product(R.drawable.img_23, "Yoga Mat 6mm", "₹599", "Gym", "High-density TPE yoga mat.", 4.0f));
        allProducts.add(new Product(R.drawable.img_24, "Pull Up Bar", "₹1,299", "Gym", "Doorway pull-up bar.", 4.4f));

        // Sports Products
        allProducts.add(new Product(R.drawable.img_5, "Pro Cricket Bat", "₹2,599", "Sports", "Grade 1 English Willow.", 4.8f));
        allProducts.add(new Product(R.drawable.img_12, "Basketball Size 7", "₹1,199", "Sports", "Official size 7 basketball.", 4.2f));
        allProducts.add(new Product(R.drawable.img_9, "Badminton Racket", "₹1,799", "Sports", "Ultra-light graphite frame.", 4.5f));
        allProducts.add(new Product(R.drawable.img_13, "Football Size 5", "₹999", "Sports", "FIFA quality match ball.", 3.9f));
        allProducts.add(new Product(R.drawable.img_6, "Tennis Racket", "₹3,299", "Sports", "Professional carbon fiber racket.", 4.6f));
        allProducts.add(new Product(R.drawable.img_11, "Table Tennis Set", "₹1,499", "Sports", "Paddles and balls set.", 4.3f));
        allProducts.add(new Product(R.drawable.img_14, "Swimming Goggles", "₹699", "Sports", "Anti-fog goggles.", 4.1f));
        allProducts.add(new Product(R.drawable.img_7, "Volleyball V5M5000", "₹2,499", "Sports", "Official match ball.", 4.7f));
        allProducts.add(new Product(R.drawable.img_8, "Hockey Stick 36.5\"", "₹2,199", "Sports", "Carbon composite hockey stick.", 4.0f));
        allProducts.add(new Product(R.drawable.img_10, "Skateboard Maple", "₹1,999", "Sports", "7-layer Canadian maple deck.", 4.4f));
    }

    private void filter(String text) {
        List<Product> filteredList = new ArrayList<>();
        for (Product item : allProducts) {
            if (item.name.toLowerCase().contains(text.toLowerCase()) || 
                item.category.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
    }
}