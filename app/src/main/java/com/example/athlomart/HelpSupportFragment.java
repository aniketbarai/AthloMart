package com.example.athlomart;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

public class HelpSupportFragment extends Fragment {

    public HelpSupportFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_help_support, container, false);

        ImageView backBtn = view.findViewById(R.id.backBtn);
        View contactEmail = view.findViewById(R.id.contactEmail);
        View contactPhone = view.findViewById(R.id.contactPhone);

        backBtn.setOnClickListener(v -> {
            if (getFragmentManager() != null) {
                getFragmentManager().popBackStack();
            }
        });

        contactEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:support@athlomart.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Query regarding AthloMart");
            startActivity(Intent.createChooser(intent, "Send Email"));
        });

        contactPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+919876543210"));
            startActivity(intent);
        });

        return view;
    }
}