package com.example.mydesign;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private ListView cartListView;
    private CartListAdapter cartListAdapter;
    private List<Product> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartListView = findViewById(R.id.cart_list_view);

        // Fetch items from the cart
        cartItems = cart.getInstance().getCartItems();

        // Set up the adapter for the cart list
        cartListAdapter = new CartListAdapter(this, R.layout.cart_list_items, cartItems);
        cartListView.setAdapter(cartListAdapter);
    }

    public void addAddress(View view) {
        if (cartItems.isEmpty()) {
            // Ensure cart is not empty before proceeding
            Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate total amount and quantities
        double totalAmount = 0;
        int totalQuantity = 0;
        String productName = "";
        String productImage = "";

        for (Product product : cartItems) {
            totalAmount += product.getTotalPrice(); // Assuming getTotalPrice() returns price * quantity
            totalQuantity += product.getQuantity(); // Assuming getQuantity() returns product quantity

            // Get the first product's name and image for order summary
            if (productName.isEmpty() && productImage.isEmpty()) {
                productName = product.getProductName();
                productImage = product.getImageUrl();
            }
        }

        // Pass cart data to Address activity
        Intent intent = new Intent(this, address.class);
        intent.putExtra("productImage", productImage);
        intent.putExtra("productName", productName);
        intent.putExtra("quantity", totalQuantity);
        intent.putExtra("totalAmount", totalAmount);
        startActivity(intent);
    }
}
