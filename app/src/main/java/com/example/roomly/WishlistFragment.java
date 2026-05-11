package com.example.roomly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WishlistFragment extends Fragment {

    private RecyclerView recyclerView;
    private View emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wishlist, container, false);
        
        recyclerView = view.findViewById(R.id.recycler_wishlist);
        emptyState = view.findViewById(R.id.empty_wishlist_state);
        
        setupRecyclerView();
        return view;
    }

    private void setupRecyclerView() {
        List<Room> wishlistRooms = WishlistRepository.getInstance().getWishlist();
        
        if (wishlistRooms.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            
            // Reusing RoomAdapter for the wishlist
            RoomAdapter adapter = new RoomAdapter(getContext(), wishlistRooms, room -> {
                // When "Book Now" is clicked from wishlist, show the same booking panel
                // This would ideally call a method in HomeFragment or a shared listener, 
                // but for simplicity we can show a toast or handle it via a callback if needed.
                // For now, let's just show the detail dialog again.
                if (getActivity() instanceof UserPanelActivity) {
                    // We could implement a shared method in activity to show booking sheet
                    android.widget.Toast.makeText(getContext(), "Booking from wishlist coming soon!", android.widget.Toast.LENGTH_SHORT).show();
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(adapter);

            adapter.setOnRemoveClickListener(room -> {
                new com.google.android.material.dialog.MaterialAlertDialogBuilder(getContext())
                        .setTitle("Remove Item")
                        .setMessage("Are you sure you want to remove this item?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            WishlistRepository.getInstance().removeFromWishlist(room);
                            setupRecyclerView();
                            android.widget.Toast.makeText(getContext(), "Removed from wishlist", android.widget.Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("No", null)
                        .show();
            });
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh wishlist when switching to this fragment
        setupRecyclerView();
    }
}
