package com.example.mydesign.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mydesign.R;
import com.example.mydesign.equipmentpage;
import com.example.mydesign.fertilizerpages;
import com.example.mydesign.machinerypage;
import com.example.mydesign.pesticidepage;
import com.example.mydesign.seedspage;
import com.example.mydesign.suppliespage;

public class HomeFragment extends Fragment {

    private RelativeLayout fertilizerLayout, pesticideLayout, seedsLayout;
    private RelativeLayout machineryLayout, suppliesLayout, equipmentLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Ensure 'activity_testing.xml' is used in HomeFragment
        View view = inflater.inflate(R.layout.activity_testing, container, false);

        // Initialize category layouts (ensure these IDs match activity_testing.xml)
        fertilizerLayout = view.findViewById(R.id.fertilizerLayout);
        pesticideLayout = view.findViewById(R.id.pesticideLayout);
        seedsLayout = view.findViewById(R.id.seedsLayout);
        machineryLayout = view.findViewById(R.id.machineryLayout);
        suppliesLayout = view.findViewById(R.id.suppliesLayout);
        equipmentLayout = view.findViewById(R.id.equipmentLayout);

        // Set click listeners for each category
        setCategoryClickListeners();

        return view;
    }

    private void setCategoryClickListeners() {
        machineryLayout.setOnClickListener(v -> openCategory(machinerypage.class));
        fertilizerLayout.setOnClickListener(v -> openCategory(fertilizerpages.class));
        pesticideLayout.setOnClickListener(v -> openCategory(pesticidepage.class));
        seedsLayout.setOnClickListener(v -> openCategory(seedspage.class));
        suppliesLayout.setOnClickListener(v -> openCategory(suppliespage.class));
        equipmentLayout.setOnClickListener(v -> openCategory(equipmentpage.class));
    }

    // Helper method to open category pages
    private void openCategory(Class<?> targetActivity) {
        Intent intent = new Intent(getActivity(), targetActivity);
        startActivity(intent);
    }
}
