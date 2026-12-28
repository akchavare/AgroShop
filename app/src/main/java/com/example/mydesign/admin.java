package com.example.mydesign;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mydesign.fragment.HomeFragment;

public class admin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);
    }

    public void addProduct(View view) {

        startActivity(new Intent(this,add_product.class));
    }

    public void shopping(View view) {
        startActivity(new Intent(this, dashboardactivity.class));
    }
}