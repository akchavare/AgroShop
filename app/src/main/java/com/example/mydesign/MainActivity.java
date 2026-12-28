package com.example.mydesign;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    private EditText name, phone, taluka, pincode;
    private Spinner districtSpinner;
    private String selectedDistrict;

    private Button btn, b1;
    FirebaseDatabase database;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        database = FirebaseDatabase.getInstance();
        reference = database.getReference("users");

        btn = findViewById(R.id.b2);
        name = findViewById(R.id.e1);
        phone = findViewById(R.id.e2);
        taluka = findViewById(R.id.e4);
        pincode = findViewById(R.id.e5);
        b1 = findViewById(R.id.b1);
        districtSpinner = findViewById(R.id.district_spinner);

        // All districts of Maharashtra
        String[] districts = {
                "Select District", "Ahmednagar", "Akola", "Amravati", "Aurangabad", "Beed", "Bhandara",
                "Buldhana", "Chandrapur", "Dhule", "Gadchiroli", "Gondia", "Hingoli", "Jalgaon",
                "Jalna", "Kolhapur", "Latur", "Mumbai City", "Mumbai Suburban", "Nagpur", "Nanded",
                "Nandurbar", "Nashik", "Osmanabad", "Palghar", "Parbhani", "Pune", "Raigad",
                "Ratnagiri", "Sangli", "Satara", "Sindhudurg", "Solapur", "Thane", "Wardha",
                "Washim", "Yavatmal"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, districts);
        districtSpinner.setAdapter(adapter);

        // Get selected district
        districtSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedDistrict = districts[position];  // Store selected district
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedDistrict = "";
            }
        });

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Login Button Clicked", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, loginpage.class);
                startActivity(intent);
            }
        });

        b1.setOnClickListener(v -> {
            String s1 = name.getText().toString().trim();
            String s2 = phone.getText().toString().trim();
            String s3 = selectedDistrict;
            String s4 = taluka.getText().toString().trim();
            String s5 = pincode.getText().toString().trim();

            if (validateInput(s1, s2, s3, s4, s5)) {
                HelperClass helperClass = new HelperClass(s1, s2, s3, s4, s5);

                // Save user data to Firebase
                reference.child(s2).setValue(helperClass).addOnSuccessListener(unused -> {
                    Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();

                    // Redirect to Login Page after successful registration
                    Intent intent = new Intent(MainActivity.this, loginpage.class);
                    startActivity(intent);
                    finish();  // Prevent going back to registration page
                }).addOnFailureListener(e -> {
                    Toast.makeText(MainActivity.this, "Registration Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private boolean validateInput(String s1, String s2, String s3, String s4, String s5) {
        if (TextUtils.isEmpty(s1) || !s1.matches("^[a-zA-Z\\s\\.]+$")) {
            name.setError("Enter a valid name (only alphabets)");
            name.requestFocus();
            return false;
        }

        if (TextUtils.isEmpty(s2) || !s2.matches("^[0-9]{10}$")) {
            phone.setError("Enter a valid 10-digit phone number");
            phone.requestFocus();
            return false;
        }

        if ("Select District".equals(s3)) {
            Toast.makeText(MainActivity.this, "Please select a valid district", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (TextUtils.isEmpty(s4) || !s4.matches("^[a-zA-Z\\s\\.]+$")) {
            taluka.setError("Enter a valid taluka");
            taluka.requestFocus();
            return false;
        }

        if (TextUtils.isEmpty(s5) || !s5.matches("^[0-9]{6}$")) {
            pincode.setError("Enter a valid 6-digit pincode");
            pincode.requestFocus();
            return false;
        }
        return true;
    }
}