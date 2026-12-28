package com.example.mydesign;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.mydesign.fragment.CropInfoFragment;
import com.example.mydesign.fragment.HomeFragment;
import com.example.mydesign.fragment.OrderFragment;
import com.example.mydesign.fragment.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class dashboardactivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboardactivity);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // Load HomeFragment by default (shows 'activity_testing.xml')
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
        }

        // Handle Bottom Navigation Selection
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment(); // Displays 'activity_testing.xml'
            } else if (item.getItemId() == R.id.nav_orders) {
                selectedFragment = new OrderFragment(); // Displays Orders
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment(); // Displays Profile
            }else if (item.getItemId() == R.id.nav_cropinfo) {
                selectedFragment = new CropInfoFragment(); // Displays Profile
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });
    }
}
