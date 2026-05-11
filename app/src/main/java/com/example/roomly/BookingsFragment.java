package com.example.roomly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookingsFragment extends Fragment implements BookingsAdapter.OnBookingRemovedListener {

    private RecyclerView recyclerView;
    private BookingsAdapter adapter;
    private View emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);
        
        recyclerView = view.findViewById(R.id.recycler_bookings);
        emptyState = view.findViewById(R.id.empty_state);
        
        setupRecyclerView();
        return view;
    }

    private void setupRecyclerView() {
        List<Booking> bookingList = BookingRepository.getInstance().getBookings();
        
        if (bookingList.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            
            adapter = new BookingsAdapter(getContext(), bookingList, this);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public void onBookingRemoved(Booking booking) {
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(requireContext())
                .setTitle("Cancel Booking")
                .setMessage("Are you sure you want to cancel this booking?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    BookingRepository.getInstance().removeBooking(booking);
                    setupRecyclerView(); // Refresh the UI
                    Toast.makeText(getContext(), "Booking cancelled", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh list when switching back to this fragment
        setupRecyclerView();
    }
}
