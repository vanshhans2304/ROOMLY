package com.example.roomly;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class HomeFragment extends Fragment {

    private RoomAdapter adapter;
    private List<Room> allRooms;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        
        setupRooms();
        setupRecyclerView(view);
        setupFilter(view);
        
        return view;
    }

    private void setupRooms() {
        allRooms = new ArrayList<>();
        allRooms.add(new Room("Ocean View Deluxe", "₹1,250", "4.9", "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=500&q=80", 
            Arrays.asList("https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=500&q=80", "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=500&q=80", "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=500&q=80")));
        
        allRooms.add(new Room("Modern City Loft", "₹1,100", "4.6", "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=500&q=80",
            Arrays.asList("https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=500&q=80", "https://images.unsplash.com/photo-1560448204-61dc36dc98c8?w=500&q=80", "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=500&q=80")));

        allRooms.add(new Room("Royal Presidential Suite", "₹2,700", "5.0", "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=500&q=80",
            Arrays.asList("https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=500&q=80", "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=500&q=80", "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=500&q=80")));

        allRooms.add(new Room("Cozy Garden Cottage", "₹550", "4.8", "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=500&q=80",
            Arrays.asList("https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=500&q=80", "https://images.unsplash.com/photo-1510798831971-661eb04b3739?w=500&q=80", "https://images.unsplash.com/photo-1449156001437-3a144f747f0a?w=500&q=80")));

        allRooms.add(new Room("Azure Beachfront Villa", "₹2,100", "4.9", "https://images.unsplash.com/photo-1540518614846-7eded433c457?w=500&q=80",
            Arrays.asList("https://images.unsplash.com/photo-1540518614846-7eded433c457?w=500&q=80", "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2?w=500&q=80", "https://images.unsplash.com/photo-1499916078039-922301b0eb9b?w=500&q=80")));
            
        // Add more default rooms with a single image for now
        allRooms.add(new Room("Nordic Minimalist Den", "₹650", "4.6", "https://images.unsplash.com/photo-1598928506311-c55ded91a20c?w=500&q=80"));
        allRooms.add(new Room("Urban Chic Studio", "₹950", "4.4", "https://images.unsplash.com/photo-1560448204-61dc36dc98c8?w=500&q=80"));
        allRooms.add(new Room("Sunset Horizon Suite", "₹1,800", "4.8", "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=500&q=80"));
        allRooms.add(new Room("Mountain View Lodge", "₹1,100", "4.6", "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=500&q=80"));
        allRooms.add(new Room("Luxury Pearl Suite", "₹2,400", "4.9", "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=500&q=80"));
    }

    private void setupRecyclerView(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.recycler_rooms);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RoomAdapter(getContext(), new ArrayList<>(allRooms), this::showRoomDetails);
        recyclerView.setAdapter(adapter);
    }

    private void setupFilter(View view) {
        ChipGroup chipGroup = view.findViewById(R.id.chip_group_categories);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                adapter.updateList(allRooms);
                return;
            }
            int checkedId = checkedIds.get(0);
            if (checkedId == R.id.chip_all) {
                adapter.updateList(allRooms);
            } else if (checkedId == R.id.chip_deluxe) {
                List<Room> deluxeRooms = new ArrayList<>();
                for (Room room : allRooms) {
                    if (room.getName().contains("Deluxe") || room.getName().contains("Royal") || room.getName().contains("Villa") || room.getName().contains("Pearl")) {
                        deluxeRooms.add(room);
                    }
                }
                adapter.updateList(deluxeRooms);
            } else if (checkedId == R.id.chip_suite) {
                List<Room> suiteRooms = new ArrayList<>();
                for (Room room : allRooms) {
                    if (room.getName().contains("Suite")) {
                        suiteRooms.add(room);
                    }
                }
                adapter.updateList(suiteRooms);
            } else if (checkedId == R.id.chip_standard) {
                List<Room> standardRooms = new ArrayList<>();
                for (Room room : allRooms) {
                    if (room.getName().contains("Cottage") || room.getName().contains("Loft") || room.getName().contains("Den") || room.getName().contains("Studio")) {
                        standardRooms.add(room);
                    }
                }
                adapter.updateList(standardRooms);
            }
        });
    }

    private void showRoomDetails(Room room) {
        final Dialog dialog = new Dialog(requireContext(), android.R.style.Theme_Material_Light_NoActionBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_room_details);

        ViewPager2 viewPager = dialog.findViewById(R.id.detail_view_pager);
        TabLayout tabLayout = dialog.findViewById(R.id.detail_tab_indicator);
        TextView nameTv = dialog.findViewById(R.id.detail_room_name);
        TextView priceTv = dialog.findViewById(R.id.detail_room_price);
        ImageButton backBtn = dialog.findViewById(R.id.btn_back);
        ImageButton wishlistBtn = dialog.findViewById(R.id.btn_add_to_wishlist);
        MaterialButton bookNowBtn = dialog.findViewById(R.id.btn_book_now_detail);

        nameTv.setText(room.getName());
        String priceText = room.getPrice() + "/night";
        priceTv.setText(priceText);

        // Set up ViewPager2 with multiple images
        DetailImageAdapter imageAdapter = new DetailImageAdapter(room.getDetailImages());
        viewPager.setAdapter(imageAdapter);

        // Connect TabLayout with ViewPager2
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {}).attach();

        // Wishlist logic
        updateWishlistButton(wishlistBtn, room);
        wishlistBtn.setOnClickListener(v -> {
            if (WishlistRepository.getInstance().isInWishlist(room)) {
                WishlistRepository.getInstance().removeFromWishlist(room);
                Toast.makeText(getContext(), "Removed from Wishlist", Toast.LENGTH_SHORT).show();
            } else {
                WishlistRepository.getInstance().addToWishlist(room);
                Toast.makeText(getContext(), "Added to Wishlist", Toast.LENGTH_SHORT).show();
            }
            updateWishlistButton(wishlistBtn, room);
        });

        backBtn.setOnClickListener(v -> dialog.dismiss());
        bookNowBtn.setOnClickListener(v -> {
            dialog.dismiss();
            showBookingPanel(room);
        });

        dialog.show();
    }

    private void updateWishlistButton(ImageButton btn, Room room) {
        if (WishlistRepository.getInstance().isInWishlist(room)) {
            btn.setImageResource(R.drawable.ic_wishlist_24); // Solid heart
            btn.setColorFilter(Color.RED);
        } else {
            btn.setImageResource(R.drawable.ic_wishlist_24); // Outline heart would be better but using same for now
            btn.setColorFilter(Color.GRAY);
        }
    }

    private void showBookingPanel(Room room) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View sheetView = getLayoutInflater().inflate(R.layout.layout_booking_sheet, null, false);
        bottomSheetDialog.setContentView(sheetView);

        TextView nameTv = sheetView.findViewById(R.id.sheet_room_name);
        TextView priceTv = sheetView.findViewById(R.id.sheet_room_price);
        TextInputEditText customerNameInput = sheetView.findViewById(R.id.customer_name_input);
        TextInputEditText dateInput = sheetView.findViewById(R.id.date_input);
        TextInputEditText checkoutInput = sheetView.findViewById(R.id.checkout_date_input);
        TextInputEditText guestCountInput = sheetView.findViewById(R.id.guest_count_input);
        MaterialButton confirmBtn = sheetView.findViewById(R.id.btn_confirm_booking);

        nameTv.setText(room.getName());
        String priceText = room.getPrice() + " / night";
        priceTv.setText(priceText);

        final Calendar checkInCal = Calendar.getInstance();
        final Calendar checkOutCal = Calendar.getInstance();
        checkOutCal.add(Calendar.DAY_OF_MONTH, 1);

        updateDateLabel(dateInput, checkInCal);
        updateDateLabel(checkoutInput, checkOutCal);

        dateInput.setOnClickListener(v -> new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
            checkInCal.set(Calendar.YEAR, year);
            checkInCal.set(Calendar.MONTH, month);
            checkInCal.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateDateLabel(dateInput, checkInCal);
            
            if (checkOutCal.before(checkInCal) || checkOutCal.equals(checkInCal)) {
                checkOutCal.setTime(checkInCal.getTime());
                checkOutCal.add(Calendar.DAY_OF_MONTH, 1);
                updateDateLabel(checkoutInput, checkOutCal);
            }
        }, checkInCal.get(Calendar.YEAR), checkInCal.get(Calendar.MONTH), checkInCal.get(Calendar.DAY_OF_MONTH)).show());

        checkoutInput.setOnClickListener(v -> {
            DatePickerDialog dpd = new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
                checkOutCal.set(Calendar.YEAR, year);
                checkOutCal.set(Calendar.MONTH, month);
                checkOutCal.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                updateDateLabel(checkoutInput, checkOutCal);
            }, checkOutCal.get(Calendar.YEAR), checkOutCal.get(Calendar.MONTH), checkOutCal.get(Calendar.DAY_OF_MONTH));
            dpd.getDatePicker().setMinDate(checkInCal.getTimeInMillis() + 86400000);
            dpd.show();
        });

        confirmBtn.setOnClickListener(v -> {
            String name = Objects.requireNonNull(customerNameInput.getText()).toString();
            String guests = Objects.requireNonNull(guestCountInput.getText()).toString();

            if (name.isEmpty()) {
                customerNameInput.setError("Please enter your name");
                return;
            }
            if (guests.isEmpty() || guests.equals("0")) {
                guestCountInput.setError("Invalid guest count");
                return;
            }

            String inDate = Objects.requireNonNull(dateInput.getText()).toString();
            String outDate = Objects.requireNonNull(checkoutInput.getText()).toString();
            
            Booking newBooking = new Booking(room.getName(), room.getPrice(), inDate, outDate, name, guests, room.getImageUrl());
            
            // Save to SQLite Database for persistence across app restarts and Admin access
            try (DatabaseHelper dbHelper = new DatabaseHelper(getContext())) {
                dbHelper.addBooking(newBooking);
            }
            
            // Also keep in memory for immediate UI updates if needed
            BookingRepository.getInstance().addBooking(newBooking);

            Toast.makeText(getContext(), "Room Booked Successfully!", Toast.LENGTH_SHORT).show();
            bottomSheetDialog.dismiss();
        });

        bottomSheetDialog.show();
    }

    private void updateDateLabel(TextInputEditText editText, Calendar calendar) {
        String format = "dd MMM yyyy";
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(format, Locale.getDefault());
        editText.setText(sdf.format(calendar.getTime()));
    }
}
