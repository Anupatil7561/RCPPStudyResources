package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

public class HomeFragment extends Fragment {
    CardView cvCO, cvCE, cvME, cvEE;
    String branch = "";
    HomeActivity homeActivity;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize homeActivity properly
        if (getActivity() instanceof HomeActivity) {
            homeActivity = (HomeActivity) getActivity();
        } else {
            // Handle the case where getActivity() does not return HomeActivity
            // For example, show a toast or log an error
            Toast.makeText(getContext(), "Error: getActivity() is not an instance of HomeActivity", Toast.LENGTH_SHORT).show();
            return view; // Return view without further initialization
        }

        cvCO = view.findViewById(R.id.cvCO);
        cvCO.setOnClickListener(v -> {
            homeActivity.deptSelected = "CO";
            homeActivity.showSemesterFragment();
        });

        cvCE = view.findViewById(R.id.cvCE);
        cvCE.setOnClickListener(v -> {
            homeActivity.deptSelected = "CE";
            homeActivity.showSemesterFragment();
        });

        cvME = view.findViewById(R.id.cvME);
        cvME.setOnClickListener(v -> {
            homeActivity.deptSelected = "ME";
            homeActivity.showSemesterFragment();
        });

        cvEE = view.findViewById(R.id.cvEE);
        cvEE.setOnClickListener(v -> {
            homeActivity.deptSelected = "EE";
            homeActivity.showSemesterFragment();
        });

        return view;
    }
}
