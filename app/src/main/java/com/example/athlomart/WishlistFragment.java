package com.example.athlomart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WishlistFragment extends Fragment {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    ImageView backBtn;
    LinearLayout emptyWishlistLayout;

    public WishlistFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wishlist, container, false);

        recyclerView = view.findViewById(R.id.wishlistRecycler);
        backBtn = view.findViewById(R.id.backBtn);
        emptyWishlistLayout = view.findViewById(R.id.emptyWishlistLayout);

        backBtn.setOnClickListener(v -> {
            if (getFragmentManager() != null) {
                getFragmentManager().popBackStack();
            }
        });

        List<Product> wishlist = WishlistManager.getInstance().getWishlist();

        if (wishlist.isEmpty()) {
            emptyWishlistLayout.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyWishlistLayout.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
            adapter = new ProductAdapter(requireContext(), wishlist);
            recyclerView.setAdapter(adapter);
        }

        return view;
    }
}