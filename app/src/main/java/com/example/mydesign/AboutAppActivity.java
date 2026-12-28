package com.example.mydesign;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AboutAppActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_app);

        // Set the title in the action bar (Optional)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About AgroShop");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Enables back button
        }
    }

    // Handle back button click
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Close the activity and go back
        return true;
    }
}