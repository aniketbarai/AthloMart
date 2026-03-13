package com.example.athlomart;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileFragment extends Fragment {

    TextView profileName, profileEmail, logoutBtn;
    TextView addressSetting, paymentSetting, helpSetting;
    View ordersAction, wishlistAction, cartAction;
    Button editProfileBtn;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_profile_fragment, container, false);

        // Initialize Views
        profileName = view.findViewById(R.id.profileName);
        profileEmail = view.findViewById(R.id.profileEmail);
        logoutBtn = view.findViewById(R.id.logoutBtn);
        
        editProfileBtn = view.findViewById(R.id.editProfileBtn);
        
        ordersAction = view.findViewById(R.id.ordersAction);
        wishlistAction = view.findViewById(R.id.wishlistAction);
        cartAction = view.findViewById(R.id.cartAction);
        
        addressSetting = view.findViewById(R.id.addressSetting);
        paymentSetting = view.findViewById(R.id.paymentSetting);
        helpSetting = view.findViewById(R.id.helpSetting);

        // Load user data from SharedPreferences
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String name = sharedPreferences.getString("username", "User");
        String email = sharedPreferences.getString("email", "user@email.com");

        profileName.setText(name);
        profileEmail.setText(email);

        // Set Click Listeners
        
        editProfileBtn.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Edit Profile feature coming soon!", Toast.LENGTH_SHORT).show());

        // Updated to navigate to Order History Fragment
        ordersAction.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new OrderHistoryFragment())
                    .addToBackStack(null)
                    .commit();
        });

        wishlistAction.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new WishlistFragment())
                    .addToBackStack(null)
                    .commit();
        });

        cartAction.setOnClickListener(v -> {
            // Switch to Cart Fragment via MainActivity
            if (getActivity() instanceof MainActivity) {
                BottomNavigationView nav = getActivity().findViewById(R.id.bottom_navigation);
                nav.setSelectedItemId(R.id.nav_cart);
            }
        });

        addressSetting.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Saved Address: 123 Fitness Street, Mumbai", Toast.LENGTH_LONG).show());

        paymentSetting.setOnClickListener(v -> 
            Toast.makeText(getContext(), "No saved cards found", Toast.LENGTH_SHORT).show());

        helpSetting.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HelpSupportFragment())
                    .addToBackStack(null)
                    .commit();
        });

        logoutBtn.setOnClickListener(v -> {
            // Clear SharedPreferences on logout
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();

            // Redirect to LoginActivity
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }
}
