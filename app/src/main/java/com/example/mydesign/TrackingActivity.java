package com.example.mydesign;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TrackingActivity extends AppCompatActivity {

    private TextView statusText;
    private ImageView stepOrderPlaced, stepShipped, stepOutForDelivery, stepDelivered;
    private View progress1, progress2, progress3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracking);

        statusText = findViewById(R.id.statusText);
        stepOrderPlaced = findViewById(R.id.stepOrderPlaced);
        stepShipped = findViewById(R.id.stepShipped);
        stepOutForDelivery = findViewById(R.id.stepOutForDelivery);
        stepDelivered = findViewById(R.id.stepDelivered);
        progress1 = findViewById(R.id.progress1);
        progress2 = findViewById(R.id.progress2);
        progress3 = findViewById(R.id.progress3);

        String orderStatus = getIntent().getStringExtra("orderStatus");
        if (orderStatus == null || orderStatus.isEmpty()) {
            orderStatus = "Order Placed";
        }

        updateTrackingUI(orderStatus);
    }

    private void updateTrackingUI(String orderStatus) {
        runOnUiThread(() -> {
            statusText.setText(orderStatus);

            // Reset all colors to gray
            int defaultColor = Color.GRAY;
            int activeColor = Color.GREEN;

            stepOrderPlaced.setColorFilter(defaultColor);
            stepShipped.setColorFilter(defaultColor);
            stepOutForDelivery.setColorFilter(defaultColor);
            stepDelivered.setColorFilter(defaultColor);
            progress1.setBackgroundColor(defaultColor);
            progress2.setBackgroundColor(defaultColor);
            progress3.setBackgroundColor(defaultColor);

            // Update UI based on status
            switch (orderStatus) {
                case "Order Placed":
                    stepOrderPlaced.setColorFilter(activeColor);
                    break;
                case "Shipped":
                    stepOrderPlaced.setColorFilter(activeColor);
                    stepShipped.setColorFilter(activeColor);
                    progress1.setBackgroundColor(activeColor);
                    break;
                case "Out for Delivery":
                    stepOrderPlaced.setColorFilter(activeColor);
                    stepShipped.setColorFilter(activeColor);
                    stepOutForDelivery.setColorFilter(activeColor);
                    progress1.setBackgroundColor(activeColor);
                    progress2.setBackgroundColor(activeColor);
                    break;
                case "Delivered":
                    stepOrderPlaced.setColorFilter(activeColor);
                    stepShipped.setColorFilter(activeColor);
                    stepOutForDelivery.setColorFilter(activeColor);
                    stepDelivered.setColorFilter(activeColor);
                    progress1.setBackgroundColor(activeColor);
                    progress2.setBackgroundColor(activeColor);
                    progress3.setBackgroundColor(activeColor);
                    break;
                default:
                    statusText.setText("Unknown Status");
                    break;
            }
        });
    }
}