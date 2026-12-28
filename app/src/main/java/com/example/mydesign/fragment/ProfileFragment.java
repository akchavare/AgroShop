package com.example.mydesign.fragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.mydesign.AboutAppActivity;
import com.example.mydesign.R;
import com.example.mydesign.loginpage;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {

    private ImageView userIcon;
    private EditText profileName, profilePhone, profileDistrict, profileTaluka, profilePincode;
    private Button editButton, saveButton, logoutButton, aboutAppButton;
    private DatabaseReference databaseReference;
    private String phoneNumber;
    private SharedPreferences sharedPreferences;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.profilefragment, container, false);

        // Initialize UI components
        userIcon = view.findViewById(R.id.user_icon);
        profileName = view.findViewById(R.id.profile_name);
        profilePhone = view.findViewById(R.id.profile_phone);
        profileDistrict = view.findViewById(R.id.profile_district);
        profileTaluka = view.findViewById(R.id.profile_taluka);
        profilePincode = view.findViewById(R.id.profile_pincode);
        editButton = view.findViewById(R.id.edit_button);
        saveButton = view.findViewById(R.id.save_button);
        logoutButton = view.findViewById(R.id.logout_button);

        Button aboutAppButton = view.findViewById(R.id.about_app_button);
        aboutAppButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AboutAppActivity.class);
            startActivity(intent);
        });

        // Initialize Firebase Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Access SharedPreferences to retrieve phone number
        sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", requireContext().MODE_PRIVATE);
        phoneNumber = sharedPreferences.getString("phone", null);

        if (phoneNumber != null) {
            loadUserData(phoneNumber);
        } else {
            Toast.makeText(getContext(), "Error: User not logged in!", Toast.LENGTH_SHORT).show();
            logoutUser();
        }

        // Edit Button: Enable input fields for editing
        editButton.setOnClickListener(v -> enableEditing());

        // Save Button: Save updated profile
        saveButton.setOnClickListener(v -> saveUserProfile());

        // Logout Button: Clear session and log out
        logoutButton.setOnClickListener(v -> logoutUser());

        return view;
    }

    // Load user data from Firebase
    private void loadUserData(String phone) {
        databaseReference.child(phone).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Populate fields with user data
                    profileName.setText(snapshot.child("name").getValue(String.class));
                    profilePhone.setText(snapshot.child("phone").getValue(String.class));
                    profileDistrict.setText(snapshot.child("district").getValue(String.class));
                    profileTaluka.setText(snapshot.child("taluka").getValue(String.class));
                    profilePincode.setText(snapshot.child("pincode").getValue(String.class));
                    disableEditing(); // Disable editing initially
                } else {
                    Toast.makeText(getContext(), "User data not found!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Enable editing of profile fields
    private void enableEditing() {
        profileName.setEnabled(true);
        profileDistrict.setEnabled(true);
        profileTaluka.setEnabled(true);
        profilePincode.setEnabled(true);
        saveButton.setVisibility(View.VISIBLE);
        editButton.setVisibility(View.GONE);
    }

    // Disable editing of profile fields
    private void disableEditing() {
        profileName.setEnabled(false);
        profileDistrict.setEnabled(false);
        profileTaluka.setEnabled(false);
        profilePincode.setEnabled(false);
        saveButton.setVisibility(View.GONE);
        editButton.setVisibility(View.VISIBLE);
    }

    // Save updated user data
    private void saveUserProfile() {
        // Get updated values
        String updatedName = profileName.getText().toString().trim();
        String updatedDistrict = profileDistrict.getText().toString().trim();
        String updatedTaluka = profileTaluka.getText().toString().trim();
        String updatedPincode = profilePincode.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(updatedName)) {
            profileName.setError("Name cannot be empty");
            return;
        }
        if (TextUtils.isEmpty(updatedDistrict)) {
            profileDistrict.setError("District cannot be empty");
            return;
        }
        if (TextUtils.isEmpty(updatedTaluka)) {
            profileTaluka.setError("Taluka cannot be empty");
            return;
        }
        if (TextUtils.isEmpty(updatedPincode) || updatedPincode.length() != 6) {
            profilePincode.setError("Enter a valid 6-digit pincode");
            return;
        }

        // Update Firebase
        databaseReference.child(phoneNumber).child("name").setValue(updatedName);
        databaseReference.child(phoneNumber).child("district").setValue(updatedDistrict);
        databaseReference.child(phoneNumber).child("taluka").setValue(updatedTaluka);
        databaseReference.child(phoneNumber).child("pincode").setValue(updatedPincode);

        // Save updated name in SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", updatedName);
        editor.apply();

        Toast.makeText(getContext(), "Profile updated successfully!", Toast.LENGTH_SHORT).show();
        disableEditing(); // Disable fields again after saving
    }

    // Logout user and clear session
    private void logoutUser() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Intent intent = new Intent(getActivity(), loginpage.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

}
