package com.example.mydesign;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class splash_screen extends AppCompatActivity {

    private static final int SPLASH_SCREEN_DELAY = 5000; // 5 seconds delay

    // Variables for animations
    Animation topAnimation, bottomAnimation;
    ImageView imageView;
    TextView logo, slogan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        // Enable full-screen display
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        // Initialize animations (Ensure these exist in res/anim folder)
        topAnimation = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        bottomAnimation = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);

        // Bind UI elements
        imageView = findViewById(R.id.imageview);
        logo = findViewById(R.id.textView);
        slogan = findViewById(R.id.textView2);

        // Apply animations
        imageView.setAnimation(topAnimation);
        logo.setAnimation(bottomAnimation);
        slogan.setAnimation(bottomAnimation);

        // Check user login status after delay
        new Handler().postDelayed(() -> {
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);

            // Redirect based on login status
            if (isLoggedIn) {
                // User is logged in - Go to dashboard (HomeFragment is loaded there)
                startActivity(new Intent(splash_screen.this, admin.class));
            } else {
                // User not logged in - Go to registration (MainActivity)
                startActivity(new Intent(splash_screen.this, MainActivity.class));
            }

            // Close splash screen
            finish();
        }, SPLASH_SCREEN_DELAY);
    }
}
