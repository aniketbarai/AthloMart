package com.example.athlomart;

import java.util.ArrayList;
import java.util.List;

public class WishlistManager {
    private static WishlistManager instance;
    private List<Product> wishlist;

    private WishlistManager() {
        wishlist = new ArrayList<>();
    }

    public static synchronized WishlistManager getInstance() {
        if (instance == null) {
            instance = new WishlistManager();
        }
        return instance;
    }

    public void addProduct(Product product) {
        if (!wishlist.contains(product)) {
            wishlist.add(product);
        }
    }

    public void removeProduct(Product product) {
        wishlist.remove(product);
    }

    public boolean isInWishlist(Product product) {
        return wishlist.contains(product);
    }

    public List<Product> getWishlist() {
        return wishlist;
    }
}
