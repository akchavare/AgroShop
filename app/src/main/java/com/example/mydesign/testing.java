package com.example.mydesign;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class testing extends AppCompatActivity {

    private RelativeLayout fertilizerLayout;
    private RelativeLayout pesticideLayout;
    private RelativeLayout seedsLayout;
    private RelativeLayout machineryLayout;
    private RelativeLayout suppliesLayout;
    private RelativeLayout equipmentLayout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_testing);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize Layouts
        fertilizerLayout = findViewById(R.id.fertilizerLayout);
        pesticideLayout = findViewById(R.id.pesticideLayout);
        seedsLayout = findViewById(R.id.seedsLayout);
        machineryLayout = findViewById(R.id.machineryLayout);
        suppliesLayout = findViewById(R.id.suppliesLayout);
        equipmentLayout = findViewById(R.id.equipmentLayout);

        // Set OnClickListeners
        fertilizerLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Fertilizer Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, fertilizerpages.class));
        });

        pesticideLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Pesticide Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, pesticidepage.class));
        });

        seedsLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Seeds Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, seedspage.class));
        });

        machineryLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Machinery Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, machinerypage.class));
        });

        suppliesLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Supplies Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, suppliespage.class));
        });

        equipmentLayout.setOnClickListener(v -> {
            Toast.makeText(testing.this, "Equipment Clicked", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(testing.this, equipmentpage.class));
        });
    }
}
