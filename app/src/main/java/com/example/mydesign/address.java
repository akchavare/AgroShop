package com.example.mydesign;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mydesign.PriceUpdater;
import com.example.mydesign.fragment.HomeFragment;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;

public class address extends AppCompatActivity {

    private EditText addressFullName, addressPhoneNumber, addressStreet, addressCity;
    private EditText addressState, addressPostalCode, addressCountry;
    private RadioGroup paymentMethodGroup;
    private RadioButton paymentCOD, paymentOnline;
    private Button btnConfirmOrder;

    private DatabaseReference databaseReference;
    private String phoneNumber;
    private SharedPreferences sharedPreferences;

    private String productImage, productName;
    private int quantity;
    private double totalAmount;

    private static final int UPI_PAYMENT_REQUEST_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);

        // Initialize Views
        addressFullName = findViewById(R.id.addressFullName);
        addressPhoneNumber = findViewById(R.id.addressPhoneNumber);
        addressStreet = findViewById(R.id.addressStreet);
        addressCity = findViewById(R.id.addressCity);
        addressState = findViewById(R.id.addressState);
        addressPostalCode = findViewById(R.id.addressPostalCode);
        addressCountry = findViewById(R.id.addressCountry);
        paymentMethodGroup = findViewById(R.id.paymentMethodGroup);
        paymentCOD = findViewById(R.id.paymentCOD);
        paymentOnline = findViewById(R.id.paymentOnline);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);

        // When the customer confirms the order
        PriceUpdater.updateProductPrice("productID123");

        // Initialize Firebase Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Retrieve phone number from SharedPreferences (Fixed)
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        phoneNumber = sharedPreferences.getString("phone", null);
        Log.d("PhoneCheck", "Phone from SharedPreferences: " + phoneNumber);

        if (phoneNumber != null) {
            fetchUserAddressFromFirebase(phoneNumber);
        } else {
            Toast.makeText(this, "Error: User not logged in!", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity if no phone number is found
        }

        // Set "India" as the default country
        addressCountry.setText("India");

        // Get Product Details from Intent
        productImage = getIntent().getStringExtra("productImage");
        productName = getIntent().getStringExtra("productName");
        quantity = getIntent().getIntExtra("quantity", 1);
        totalAmount = getIntent().getDoubleExtra("totalAmount", 0.0);

        // Display Total Amount
        TextView totalAmountText = findViewById(R.id.totalAmount);
        totalAmountText.setText("Total: Rs. " + totalAmount);

        // Confirm Order Button Click
        btnConfirmOrder.setOnClickListener(v -> {
            if (!validateInputs()) return;

            if (paymentOnline.isChecked()) {
                startGooglePay();
            } else if (paymentCOD.isChecked()) {
                placeOrder("Cash on Delivery");
            } else {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            }
        });
    }
    // Validate Input Fields
    private boolean validateInputs() {
        if (addressFullName.getText().toString().trim().isEmpty() ||
                addressPhoneNumber.getText().toString().trim().isEmpty() ||
                addressStreet.getText().toString().trim().isEmpty() ||
                addressCity.getText().toString().trim().isEmpty() ||
                addressState.getText().toString().trim().isEmpty() ||
                addressPostalCode.getText().toString().trim().isEmpty() ||
                addressCountry.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return false;
        }
        // Ensure phone number is exactly 10 digits
        if (addressPhoneNumber.getText().toString().trim().length() != 10) {
            Toast.makeText(this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    // Google Pay UPI Payment Intent
    private void startGooglePay() {
        Uri uri = Uri.parse("upi://pay")
                .buildUpon()
                .appendQueryParameter("pa", "your-merchant-vpa@upi") // UPI ID
                .appendQueryParameter("pn", "Your Merchant Name")    // Merchant Name
                .appendQueryParameter("mc", "1234")                  // Merchant Code
                .appendQueryParameter("tr", "txn" + System.currentTimeMillis()) // Transaction ID
                .appendQueryParameter("tn", "Payment for AgroShop Order") // Transaction Note
                .appendQueryParameter("am", String.valueOf(totalAmount)) // Amount
                .appendQueryParameter("cu", "INR")                   // Currency
                .build();

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, UPI_PAYMENT_REQUEST_CODE);
        } else {
            Toast.makeText(this, "Google Pay or UPI app is not installed", Toast.LENGTH_LONG).show();
        }
    }

    // Place Order in Firebase
    private void placeOrder(String paymentMethod) {
        String fullAddress = addressStreet.getText().toString().trim() + ", " +
                addressCity.getText().toString().trim() + ", " +
                addressState.getText().toString().trim() + " - " +
                addressPostalCode.getText().toString().trim() + ", " +
                addressCountry.getText().toString().trim();

        String orderId = FirebaseDatabase.getInstance().getReference("Orders").push().getKey();
        String deliveryDate = calculateDeliveryDate();

        Order order = new Order(
                addressFullName.getText().toString().trim(),
                addressPhoneNumber.getText().toString().trim(),
                fullAddress,
                paymentMethod,
                totalAmount,
                quantity,
                productImage,
                productName,
                orderId,
                deliveryDate,
                "Ordered"
        );

        DatabaseReference ordersRef = FirebaseDatabase.getInstance().getReference("Orders");
        if (orderId != null) {
            ordersRef.child(orderId).setValue(order).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(address.this, "Order Placed Successfully!", Toast.LENGTH_SHORT).show();
                    navigateToDashboard();
                } else {
                    Toast.makeText(address.this, "Order Failed. Try Again.", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // Navigate to Dashboard
    private void navigateToDashboard() {
        Intent intent = new Intent(address.this, dashboardactivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    // Calculate Delivery Date (4 to 6 days)
    private String calculateDeliveryDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, new Random().nextInt(3) + 4);
        return sdf.format(calendar.getTime());
    }

    // Handle UPI Payment Result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == UPI_PAYMENT_REQUEST_CODE) {
            if (resultCode == RESULT_OK && data != null) {
                String response = data.getStringExtra("response");
                if (response != null && response.toLowerCase().contains("success")) {
                    Toast.makeText(this, "Payment Successful", Toast.LENGTH_SHORT).show();
                    placeOrder("Online Payment");
                } else {
                    Toast.makeText(this, "Payment Failed. Try Again.", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Payment Canceled or Failed", Toast.LENGTH_SHORT).show();
            }
        }
    }
    private void fetchUserAddressFromFirebase(String phoneNumber) {
        DatabaseReference userRef = FirebaseDatabase.getInstance().getReference("users").child(phoneNumber);

        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Fetch required data from Firebase
                    String name = snapshot.child("name").getValue(String.class);
                    String taluka = snapshot.child("taluka").getValue(String.class);
                    String district = snapshot.child("district").getValue(String.class);
                    String pincode = snapshot.child("pincode").getValue(String.class);

                    // Log for debugging
                    Log.d("PhoneCheck", "Phone from SharedPreferences: " + phoneNumber);

                    // Auto-fill the fields if data is found
                    if (name != null) addressFullName.setText(name);
                    if (phoneNumber != null) addressPhoneNumber.setText(phoneNumber);
                    if (taluka != null) addressStreet.setText(taluka);
                    if (district != null) addressCity.setText(district);
                    if (pincode != null) addressPostalCode.setText(pincode);
                } else {
                    Toast.makeText(address.this, "No address found. Please enter manually.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(address.this, "Failed to fetch address: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

}