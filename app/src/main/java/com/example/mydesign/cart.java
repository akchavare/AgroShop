package com.example.mydesign;

import java.util.ArrayList;
import java.util.List;

public class cart {
    private static cart instance;
    private static List<Product> cartItems;

    private cart() {
        cartItems = new ArrayList<>();
    }

    public static synchronized cart getInstance() {
        if (instance == null) {
            instance = new cart();
        }
        return instance;
    }

    public void addItemToCart(Product product) {
        cartItems.add(product);
    }

    public static List<Product> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public static void clearCart() {
        cartItems.clear();
    }

}

