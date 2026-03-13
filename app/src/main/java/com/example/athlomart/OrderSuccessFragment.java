package com.example.athlomart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class OrderSuccessFragment extends Fragment {

    private String summary;

    public OrderSuccessFragment(String summary) {
        this.summary = summary;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_order_success, container, false);

        TextView summaryText = view.findViewById(R.id.orderSummaryText);
        Button continueBtn = view.findViewById(R.id.continueBtn);

        summaryText.setText(summary);

        continueBtn.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                BottomNavigationView nav = getActivity().findViewById(R.id.bottom_navigation);
                nav.setSelectedItemId(R.id.nav_home);
            }
        });

        return view;
    }
}