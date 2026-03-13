package com.example.athlomart;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<Product> cartList;
    private List<List<Product>> orderHistory;
    private List<OnCartDataChangeListener> listeners = new ArrayList<>();

    public interface OnCartDataChangeListener {
        void onCartDataChanged();
    }

    private CartManager() {
        cartList = new ArrayList<>();
        orderHistory = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addListener(OnCartDataChangeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(OnCartDataChangeListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (OnCartDataChangeListener listener : listeners) {
            listener.onCartDataChanged();
        }
    }

    public void addProduct(Product product) {
        int index = -1;
        for (int i = 0; i < cartList.size(); i++) {
            if (cartList.get(i).name.equals(product.name)) {
                index = i;
                break;
            }
        }
        
        if (index != -1) {
            cartList.get(index).quantity += 1;
        } else {
            product.quantity = 1;
            cartList.add(product);
        }
        notifyListeners();
    }

    public List<Product> getCartList() {
        return cartList;
    }
    
    public int getCartCount() {
        int count = 0;
        for (Product p : cartList) {
            count += p.quantity;
        }
        return count;
    }

    public void removeProduct(int position) {
        if (position >= 0 && position < cartList.size()) {
            cartList.remove(position);
            notifyListeners();
        }
    }

    public void updateQuantity() {
        notifyListeners();
    }

    public int getTotalPrice() {
        int total = 0;
        for (Product product : cartList) {
            total += product.getNumericPrice() * product.quantity;
        }
        return total;
    }

    public void checkout() {
        if (!cartList.isEmpty()) {
            // Record history (creating a new list copy)
            orderHistory.add(new ArrayList<>(cartList));
            // Clear cart
            cartList.clear();
            notifyListeners();
        }
    }

    public List<List<Product>> getOrderHistory() {
        return orderHistory;
    }
}