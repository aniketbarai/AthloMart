package com.example.athlomart;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomeFragment extends Fragment implements CartManager.OnCartDataChangeListener {

    TextView welcomeText, cartBadge;
    RecyclerView recyclerView;
    ProductAdapter adapter;

    View sportsCategory, gymCategory, cartBtn;
    ImageView profileIcon;

    ViewPager2 bannerSlider, quotesSlider;

    Handler sliderHandler = new Handler();
    Handler quoteHandler = new Handler();

    List<Product> productList;
    List<Integer> bannerList;
    List<String> quotesList;

    public HomeFragment() {}

    private Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerSlider != null && bannerSlider.getAdapter() != null) {
                int next = bannerSlider.getCurrentItem() + 1;
                bannerSlider.setCurrentItem(next, true);
            }
            sliderHandler.postDelayed(this, 3000);
        }
    };

    private Runnable quoteRunnable = new Runnable() {
        @Override
        public void run() {
            if (quotesSlider != null && quotesSlider.getAdapter() != null) {
                int next = quotesSlider.getCurrentItem() + 1;
                if (next >= quotesSlider.getAdapter().getItemCount()) {
                    next = 0;
                }
                quotesSlider.setCurrentItem(next, true);
            }
            quoteHandler.postDelayed(this, 4000);
        }
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        welcomeText = view.findViewById(R.id.welcomeText);
        recyclerView = view.findViewById(R.id.productRecycler);

        sportsCategory = view.findViewById(R.id.sportsCategory);
        gymCategory = view.findViewById(R.id.gymCategory);

        profileIcon = view.findViewById(R.id.profileIcon);
        cartBtn = view.findViewById(R.id.cartBtn);
        cartBadge = view.findViewById(R.id.cartBadge);

        bannerSlider = view.findViewById(R.id.bannerSlider);
        quotesSlider = view.findViewById(R.id.quotesSlider);

        // =========================
        // Username from Session
        // =========================
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "Athlete");
        welcomeText.setText("Hello, " + (username != null ? username : "Athlete") + " 👋");

        // =========================
        // Quotes Slider
        // =========================
        quotesList = new ArrayList<>();
        quotesList.add("“The only way to define your limits is by going beyond them.”");
        quotesList.add("“Success starts with self-discipline.”");
        quotesList.add("“Don’t stop when you’re tired. Stop when you’re done.”");
        quotesList.add("“Action is the foundational key to all success.”");
        quotesList.add("“Your body can stand almost anything. It’s your mind that you have to convince.”");
        quotesList.add("“The hard days are what make you stronger.”");
        quotesList.add("“Consistency is the key to achieving your goals.”");
        quotesList.add("“Motivation is what gets you started. Habit is what keeps you going.”");
        quotesList.add("“Doubt kills more dreams than failure ever will.”");
        quotesList.add("“Small progress is still progress.”");

        if (quotesSlider != null) {
            QuotesAdapter quotesAdapter = new QuotesAdapter(quotesList);
            quotesSlider.setAdapter(quotesAdapter);
            quoteHandler.postDelayed(quoteRunnable, 4000);
        }

        // =========================
        // Banner Slider
        // =========================
        bannerList = new ArrayList<>();
        bannerList.add(R.drawable.img_2);
        bannerList.add(R.drawable.img_3);
        bannerList.add(R.drawable.img_4);

        if (bannerSlider != null) {
            BannerAdapter bannerAdapter = new BannerAdapter(bannerList);
            bannerSlider.setAdapter(bannerAdapter);
            sliderHandler.postDelayed(sliderRunnable, 3000);
        }

        // =========================
        // Categories
        // =========================
        sportsCategory.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new SportsEquipmentFragment())
                    .addToBackStack(null)
                    .commit();
        });

        gymCategory.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new GymEquipmentFragment())
                    .addToBackStack(null)
                    .commit();
        });

        // =========================
        // Cart & Profile
        // =========================
        CartManager.getInstance().addListener(this);
        updateCartBadge();

        cartBtn.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                BottomNavigationView nav = getActivity().findViewById(R.id.bottom_navigation);
                nav.setSelectedItemId(R.id.nav_cart);
            }
        });

        profileIcon.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                BottomNavigationView nav = getActivity().findViewById(R.id.bottom_navigation);
                nav.setSelectedItemId(R.id.nav_profile);
            }
        });

        // =========================
        // Popular Items
        // =========================
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        productList = new ArrayList<>();
        // (Product list remains the same as before...)
        productList.add(new Product(R.drawable.img_15, "Adjustable Dumbbells", "₹4,999", "Gym", "Premium adjustable dumbbells.", 4.9f));
        productList.add(new Product(R.drawable.img_16, "Home Gym Bench", "₹3,499", "Gym", "Heavy-duty adjustable bench.", 4.2f));
        productList.add(new Product(R.drawable.img_17, "Resistance Band Set", "₹899", "Gym", "Set of 5 premium bands.", 3.8f));
        productList.add(new Product(R.drawable.img_5, "Pro Cricket Bat", "₹2,599", "Sports", "Grade 1 English Willow.", 4.8f));
        productList.add(new Product(R.drawable.img_12, "Basketball Size 7", "₹1,199", "Sports", "Professional composite ball.", 4.1f));

        Collections.sort(productList, (p1, p2) -> Float.compare(p2.rating, p1.rating));
        adapter = new ProductAdapter(requireContext(), productList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private void updateCartBadge() {
        int count = CartManager.getInstance().getCartCount();
        if (cartBadge != null) {
            if (count > 0) {
                cartBadge.setVisibility(View.VISIBLE);
                cartBadge.setText(String.valueOf(count));
            } else {
                cartBadge.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onCartDataChanged() {
        updateCartBadge();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        CartManager.getInstance().removeListener(this);
    }

    @Override
    public void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
        quoteHandler.removeCallbacks(quoteRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (bannerSlider != null) sliderHandler.postDelayed(sliderRunnable, 3000);
        if (quotesSlider != null) quoteHandler.postDelayed(quoteRunnable, 4000);
        updateCartBadge();
    }
}
