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

public class GymEquipmentFragment extends Fragment {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    ImageView backBtn;
    EditText searchBar;
    List<Product> gymProducts;

    public GymEquipmentFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gym_equipment, container, false);

        recyclerView = view.findViewById(R.id.gymRecycler);
        backBtn = view.findViewById(R.id.backBtn);
        searchBar = view.findViewById(R.id.searchBar);

        backBtn.setOnClickListener(v -> {
            if (getParentFragmentManager() != null) {
                getParentFragmentManager().popBackStack();
            }
        });

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        gymProducts = new ArrayList<>();
        
        // 10 Gym Products with Updated Prices
        gymProducts.add(new Product(R.drawable.img_15, "Adjustable Dumbbells", "₹28,999", "Gym",
                "Premium adjustable dumbbells replacing 15 sets of weights. Dial-up weights from 2kg to 24kg easily.", 4.9f));
        gymProducts.add(new Product(R.drawable.img_16, "Home Gym Bench", "₹8,999", "Gym",
                "Heavy-duty adjustable bench with 6 incline/decline positions. Reinforced steel for maximum stability.", 4.3f));
        gymProducts.add(new Product(R.drawable.img_17, "Resistance Band Set", "₹1,299", "Gym",
                "Set of 5 premium latex bands with handles and door anchor. Perfect for home strength training.", 4.1f));
        gymProducts.add(new Product(R.drawable.img_18, "Boxing Punching Bag", "₹4,299", "Gym",
                "Professional 4ft punching bag with shock-absorbent filling. Durable synthetic leather exterior.", 4.7f));
        gymProducts.add(new Product(R.drawable.img_19, "Ab Roller Wheel", "₹799", "Gym",
                "Double-wheel ab roller for core stability. Features ergonomic handles and non-slip rubber wheels.", 3.8f));
        gymProducts.add(new Product(R.drawable.img_20, "Power Squat Rack", "₹22,499", "Gym",
                "Industrial grade steel squat rack with pull-up bar. Rated for up to 300kg weight capacity.", 4.8f));
        gymProducts.add(new Product(R.drawable.img_21, "Kettlebell 16KG", "₹2,799", "Gym",
                "Solid cast iron kettlebell with wide textured handle. Ideal for swings, squats, and lifting.", 4.5f));
        gymProducts.add(new Product(R.drawable.img_22, "Push Up Board", "₹999", "Gym",
                "Multi-functional 9-in-1 push up system. Color-coded positions target specific upper body muscles.", 4.2f));
        gymProducts.add(new Product(R.drawable.img_23, "Yoga Mat 6mm", "₹899", "Gym",
                "High-density TPE yoga mat with anti-skid surface. Extra cushioning for joints during floor exercises.", 4.0f));
        gymProducts.add(new Product(R.drawable.img_24, "Pull Up Bar", "₹1,899", "Gym",
                "Doorway pull-up bar with no-screw installation. Padded grips for comfort and safety during use.", 4.4f));

        adapter = new ProductAdapter(requireContext(), new ArrayList<>(gymProducts));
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
        for (Product item : gymProducts) {
            if (item.name.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
    }
}