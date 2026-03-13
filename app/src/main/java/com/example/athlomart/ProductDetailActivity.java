package com.example.athlomart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProductDetailActivity extends AppCompatActivity {

    ImageView productImage, backBtn, wishlistBtn;
    TextView productName, productPrice, productDescription, productHighlights;
    RatingBar productRating;
    Button addToCartBtn, buyNowBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        productImage = findViewById(R.id.detailProductImage);
        backBtn = findViewById(R.id.backBtn);
        productName = findViewById(R.id.detailProductName);
        productPrice = findViewById(R.id.detailProductPrice);
        productDescription = findViewById(R.id.detailDescription);
        productHighlights = findViewById(R.id.detailHighlights);
        productRating = findViewById(R.id.detailRating);
        addToCartBtn = findViewById(R.id.addToCartBtn);
        buyNowBtn = findViewById(R.id.buyNowBtn);
        wishlistBtn = findViewById(R.id.wishlistBtn);

        Product product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            productImage.setImageResource(product.image);
            productName.setText(product.name);
            productPrice.setText(product.price);
            productDescription.setText(product.description);
            productHighlights.setText(product.highlights);
            productRating.setRating(product.rating);
            
            updateWishlistIcon(product);
        }

        backBtn.setOnClickListener(v -> finish());

        addToCartBtn.setOnClickListener(v -> {
            if (product != null) {
                CartManager.getInstance().addProduct(product);
                Toast.makeText(this, product.name + " added to cart!", Toast.LENGTH_SHORT).show();
            }
        });

        buyNowBtn.setOnClickListener(v -> {
            if (product != null) {
                // Add to cart first
                CartManager.getInstance().addProduct(product);
                
                // Go to MainActivity and select Cart tab
                Intent intent = new Intent(this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                intent.putExtra("OPEN_CART", true);
                startActivity(intent);
                finish();
            }
        });

        wishlistBtn.setOnClickListener(v -> {
            if (product != null) {
                if (WishlistManager.getInstance().isInWishlist(product)) {
                    WishlistManager.getInstance().removeProduct(product);
                    Toast.makeText(this, "Removed from wishlist", Toast.LENGTH_SHORT).show();
                } else {
                    WishlistManager.getInstance().addProduct(product);
                    Toast.makeText(this, "Added to wishlist!", Toast.LENGTH_SHORT).show();
                }
                updateWishlistIcon(product);
            }
        });
    }

    private void updateWishlistIcon(Product product) {
        if (WishlistManager.getInstance().isInWishlist(product)) {
            wishlistBtn.setImageResource(R.drawable.baseline_favorite_24);
            wishlistBtn.setColorFilter(getResources().getColor(R.color.accentOrange));
        } else {
            wishlistBtn.setImageResource(R.drawable.baseline_favorite_24);
            wishlistBtn.setColorFilter(getResources().getColor(android.R.color.darker_gray));
        }
    }
}