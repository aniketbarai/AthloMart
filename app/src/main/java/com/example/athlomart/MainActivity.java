package com.example.athlomart;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity implements CartManager.OnCartDataChangeListener {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable Edge-to-Edge
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            // Check for initial intent to open cart (from Buy Now)
            if (getIntent().getBooleanExtra("OPEN_CART", false)) {
                bottomNavigationView.setSelectedItemId(R.id.nav_cart);
            } else {
                loadFragment(new HomeFragment(), false, "HOME");
            }
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            String tag = "";

            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                tag = "HOME";
                // When clicking Home, clear backstack to start fresh
                getSupportFragmentManager().popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
            }
            else if (item.getItemId() == R.id.nav_cart) {
                selectedFragment = new CartFragment();
                tag = "CART";
            }
            else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
                tag = "PROFILE";
            }
            else if (item.getItemId() == R.id.nav_search) {
                selectedFragment = new SearchFragment();
                tag = "SEARCH";
            }

            return loadFragment(selectedFragment, item.getItemId() != R.id.nav_home, tag);
        });

        CartManager.getInstance().addListener(this);
        updateCartBadge();
        
        // Handle System Bar Appearance
        applySystemBarTheme();

        // Sync BottomNav selection with backstack changes
        getSupportFragmentManager().addOnBackStackChangedListener(() -> {
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            if (currentFragment instanceof HomeFragment) {
                bottomNavigationView.getMenu().findItem(R.id.nav_home).setChecked(true);
            } else if (currentFragment instanceof CartFragment) {
                bottomNavigationView.getMenu().findItem(R.id.nav_cart).setChecked(true);
            } else if (currentFragment instanceof ProfileFragment) {
                bottomNavigationView.getMenu().findItem(R.id.nav_profile).setChecked(true);
            } else if (currentFragment instanceof SearchFragment) {
                bottomNavigationView.getMenu().findItem(R.id.nav_search).setChecked(true);
            }
        });

        // Professional Back Press Handling
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                FragmentManager fm = getSupportFragmentManager();
                if (fm.getBackStackEntryCount() > 0) {
                    fm.popBackStack();
                } else {
                    // If we are at the base (Home), and Home is not selected, go to Home
                    if (bottomNavigationView.getSelectedItemId() != R.id.nav_home) {
                        bottomNavigationView.setSelectedItemId(R.id.nav_home);
                    } else {
                        // Exit the app if already on Home
                        finish();
                    }
                }
            }
        });
    }

    private void applySystemBarTheme() {
        Window window = getWindow();
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);
        
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, window.getDecorView());
        boolean isDarkMode = (getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK) 
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        
        controller.setAppearanceLightStatusBars(!isDarkMode);
        controller.setAppearanceLightNavigationBars(!isDarkMode);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        CartManager.getInstance().removeListener(this);
    }

    public void updateCartBadge() {
        int count = CartManager.getInstance().getCartCount();
        BadgeDrawable badge = bottomNavigationView.getOrCreateBadge(R.id.nav_cart);
        if (count > 0) {
            badge.setVisible(true);
            badge.setNumber(count);
            badge.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
            badge.setBadgeTextColor(getResources().getColor(android.R.color.white));
        } else {
            badge.setVisible(false);
        }
    }

    @Override
    public void onCartDataChanged() {
        updateCartBadge();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }

    private boolean loadFragment(Fragment fragment, boolean addToBackStack, String tag) {
        if (fragment != null) {
            // Avoid reloading the same fragment if it's already visible
            Fragment current = getSupportFragmentManager().findFragmentByTag(tag);
            if (current != null && current.isVisible()) {
                return true;
            }

            var transaction = getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment, tag);
            
            if (addToBackStack) {
                transaction.addToBackStack(tag);
            }
            
            transaction.commit();
            return true;
        }
        return false;
    }
}