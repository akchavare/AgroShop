package com.example.mydesign;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mydesign.fragment.HomeFragment;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class pesticidepage extends AppCompatActivity {

    private ListView pesticideListView;
    private CustomListAdapter adapter;
    private List<Product> pesticideList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesticidepage);

        pesticideListView = findViewById(R.id.pclst);
        pesticideList = new ArrayList<>();
        adapter = new CustomListAdapter(this, R.layout.product_list_item, pesticideList);
        pesticideListView.setAdapter(adapter);

        databaseReference = FirebaseDatabase.getInstance().getReference().child("products").child("pesticide");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                pesticideList.clear();

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Product product = snapshot.getValue(Product.class);
                    if (product != null) {
                        pesticideList.add(product);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Handle error
            }
        });
    }

    public void backFromFruits(View view) {
        // Redirect to HomeFragment inside dashboardActivity
        Intent intent = new Intent(this, dashboardactivity.class);
        intent.putExtra("navigateTo", "HomeFragment"); // Pass data to identify HomeFragment
        startActivity(intent);
        finish(); // Close current activity
    }
}