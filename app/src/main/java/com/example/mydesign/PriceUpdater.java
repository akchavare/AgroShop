package com.example.mydesign;

import android.util.Log;
import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.Map;

public class PriceUpdater {
    private static final String TAG = "PriceUpdater";

    // Method to update product price and order count
    public static void updateProductPrice(String productId) {
        DatabaseReference productRef = FirebaseDatabase.getInstance()
                .getReference("products")
                .child(productId);

        productRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    int currentPrice = snapshot.child("price").getValue(Integer.class);
                    int orderCount = snapshot.child("orderCount").getValue(Integer.class);

                    // Increase price by 50 and increment order count
                    int newPrice = currentPrice + 50;
                    int newOrderCount = orderCount + 1;

                    // Update data in Firebase
                    Map<String, Object> updates = new HashMap<>();
                    updates.put("price", newPrice);
                    updates.put("orderCount", newOrderCount);

                    productRef.updateChildren(updates)
                            .addOnSuccessListener(aVoid ->
                                    Log.d(TAG, "Price updated: " + newPrice))
                            .addOnFailureListener(e ->
                                    Log.e(TAG, "Error updating price", e));
                } else {
                    Log.e(TAG, "Product not found: " + productId);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e(TAG, "Firebase Error: " + error.getMessage());
            }
        });
    }
}
