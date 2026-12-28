package com.example.mydesign;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class loginpage extends AppCompatActivity {
    private EditText phone, name;
    private Button b1;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.loginpage);

        phone = findViewById(R.id.e1);
        name = findViewById(R.id.e2);
        b1 = findViewById(R.id.b1);

        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        b1.setOnClickListener(v -> {
            String sphone = phone.getText().toString().trim();
            String sname = name.getText().toString().trim();

            if (validateLogin(sphone, sname)) {
                verifyUser(sphone, sname);
            }
        });
    }

    private boolean validateLogin(String sphone, String sname) {
        if (TextUtils.isEmpty(sphone) || !sphone.matches("^[0-9]{10}$")) {
            phone.setError("Enter a valid 10-digit phone number");
            phone.requestFocus();
            return false;
        }

        if (TextUtils.isEmpty(sname) || !sname.matches("^[a-zA-Z\\s\\.]+$")) {
            name.setError("Enter a valid name (only alphabets)");
            name.requestFocus();
            return false;
        }
        return true;
    }

    private void verifyUser(String sphone, String sname) {
        databaseReference.child(sphone).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String registeredName = snapshot.child("name").getValue(String.class);
                    if (registeredName != null && registeredName.equals(sname)) {
                        // Save session for persistent login
                        saveUserSession(sphone, sname);

                        Toast.makeText(loginpage.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(loginpage.this, admin.class)); // Redirect to Dashboard
                        finish(); // Close login page
                    } else {
                        Toast.makeText(loginpage.this, "Invalid name or phone number", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(loginpage.this, "User not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(loginpage.this, "Database error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Method to save login session
    private void saveUserSession(String phone, String name) {
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", true);
        editor.putString("phone", phone);
        editor.putString("name", name);
        editor.apply();
    }
}
