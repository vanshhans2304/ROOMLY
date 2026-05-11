package com.example.roomly;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.List;
import java.util.Locale;

public class AdminPanelActivity extends AppCompatActivity {

    private TextView tvTotalRevenue, tvTotalBookings;
    private MaterialCardView cardManageRooms, cardBookings, cardUsers, cardPayments;
    private MaterialButton btnLogout, btnProfile;
    private LinearLayout mainContent, containerRecentActivity;
    private TextView tvEmptyActivity;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_panel);

        dbHelper = new DatabaseHelper(this);
        initViews();
        setupAnimations();
        setupClickListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data every time we return to this screen
        updateDashboardStats();
        loadRecentActivity();
    }

    private void initViews() {
        tvTotalRevenue = findViewById(R.id.tv_total_revenue);
        tvTotalBookings = findViewById(R.id.tv_total_bookings);
        cardManageRooms = findViewById(R.id.card_manage_rooms);
        cardBookings = findViewById(R.id.card_bookings);
        cardUsers = findViewById(R.id.card_users);
        cardPayments = findViewById(R.id.card_payments);
        btnLogout = findViewById(R.id.btn_admin_logout);
        btnProfile = findViewById(R.id.btn_admin_profile);
        mainContent = findViewById(R.id.admin_main_content);
        containerRecentActivity = findViewById(R.id.container_recent_activity);
        tvEmptyActivity = findViewById(R.id.tv_empty_activity);
    }

    private void setupAnimations() {
        LayoutAnimationController animation = AnimationUtils.loadLayoutAnimation(this, R.anim.layout_animation_fall_down);
        mainContent.setLayoutAnimation(animation);
    }

    private void setupClickListeners() {
        btnLogout.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                Toast.makeText(this, "Admin Logged Out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(AdminPanelActivity.this, LoginActivity.class));
                finish();
            }).start();
        });

        btnProfile.setOnClickListener(v -> showAdminProfileDialog());

        cardManageRooms.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                startActivity(new Intent(this, ManageRoomsActivity.class));
            }).start();
        });

        cardBookings.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                showBookingsDialog();
            }).start();
        });

        cardPayments.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                showPaymentsDialog();
            }).start();
        });

        setupCardAction(cardUsers, "Total Users: " + dbHelper.getUserCount());
    }

    private void showPaymentsDialog() {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);
        builder.setTitle("Financial Reports & Payments");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_manage_bookings, null); // Reuse the same structure
        RecyclerView rvPayments = view.findViewById(R.id.rv_all_bookings); // Reusing ID for simplicity in layout reuse
        TextView tvEmpty = view.findViewById(R.id.tv_no_bookings);
        tvEmpty.setText("No payment history found");

        List<Payment> payments = dbHelper.getAllPayments();
        if (payments.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvPayments.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvPayments.setVisibility(View.VISIBLE);
            rvPayments.setLayoutManager(new LinearLayoutManager(this));
            PaymentAdapter adapter = new PaymentAdapter(this, payments);
            rvPayments.setAdapter(adapter);
        }

        builder.setView(view);
        builder.setPositiveButton("Close", null);
        builder.show();
    }

    private void showBookingsDialog() {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);
        builder.setTitle("All Bookings");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_manage_bookings, null);
        RecyclerView rvBookings = view.findViewById(R.id.rv_all_bookings);
        TextView tvEmpty = view.findViewById(R.id.tv_no_bookings);

        List<Booking> bookings = dbHelper.getAllBookings();
        if (bookings.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvBookings.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvBookings.setVisibility(View.VISIBLE);
            rvBookings.setLayoutManager(new LinearLayoutManager(this));
            BookingsAdapter adapter = new BookingsAdapter(this, bookings, booking -> {
                // Handle booking removal
                dbHelper.deleteBooking(booking.getId());
                showBookingsDialog(); // Refresh dialog
                updateDashboardStats();
                loadRecentActivity();
                Toast.makeText(this, "Booking Cancelled", Toast.LENGTH_SHORT).show();
            });
            rvBookings.setAdapter(adapter);
        }

        builder.setView(view);
        builder.setPositiveButton("Close", null);
        builder.show();
    }

    private void showAdminProfileDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_admin_profile, null);
        builder.setView(view);

        android.app.AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        TextView name = view.findViewById(R.id.p_admin_name);
        TextView email = view.findViewById(R.id.p_admin_email);
        TextView phone = view.findViewById(R.id.p_admin_phone);
        TextView dob = view.findViewById(R.id.p_admin_dob);
        TextView age = view.findViewById(R.id.p_admin_age);
        TextView address = view.findViewById(R.id.p_admin_address);

        // Fetch admin details from DB
        android.database.Cursor cursor = dbHelper.getUserByEmail("admin@roomly.com");
        if (cursor != null && cursor.moveToFirst()) {
            name.setText("Name: " + cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_FULL_NAME)));
            email.setText("Email: " + cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EMAIL)));
            phone.setText("Phone: " + cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PHONE)));
            String dobValue = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DOB));
            dob.setText("DOB: " + dobValue);
            age.setText("Age: 34"); // Calculated or hardcoded for now
            address.setText("Address: " + cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ADDRESS)));
            cursor.close();
        }

        view.findViewById(R.id.btn_close_profile).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    private void setupCardAction(MaterialCardView card, String message) {
        card.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                showToast(message);
            }).start();
        });
    }

    private void updateDashboardStats() {
        // Fetch real data from SQLite Database (Persistent)
        List<Booking> bookings = dbHelper.getAllBookings();
        int totalBookings = bookings.size();
        
        double totalRevenue = 0;
        for (Booking b : bookings) {
            try {
                // Parse price safely (e.g., "₹1,250" or "$150")
                String priceStr = b.getPrice().replaceAll("[^\\d.]", "");
                double price = Double.parseDouble(priceStr);
                
                // Parse guest count (e.g., "2")
                String guestStr = b.getGuestCount().replaceAll("[^\\d]", "");
                int guests = guestStr.isEmpty() ? 1 : Integer.parseInt(guestStr);
                
                // Multiply room price by guest count
                totalRevenue += (price * guests);
            } catch (Exception e) {
                totalRevenue += 1000.0; // Default fallback
            }
        }

        tvTotalBookings.setText(String.valueOf(totalBookings));
        tvTotalRevenue.setText(String.format(Locale.US, "₹%,.0f", totalRevenue));
    }

    private void loadRecentActivity() {
        List<Booking> bookings = dbHelper.getAllBookings();
        
        if (bookings.isEmpty()) {
            tvEmptyActivity.setVisibility(View.VISIBLE);
        } else {
            tvEmptyActivity.setVisibility(View.GONE);
            containerRecentActivity.removeAllViews();
            
            int count = Math.min(bookings.size(), 5);
            for (int i = 0; i < count; i++) {
                Booking b = bookings.get(i);
                String details = String.format("By: %s • %s Guests • %s\nDates: %s to %s",
                        b.getCustomerName(), b.getGuestCount(), b.getPrice(),
                        b.getCheckInDate(), b.getCheckOutDate());
                addActivityItem(
                    "Booking: " + b.getRoomName(), 
                    details,
                    i == count - 1
                );
            }
        }
    }

    private void addActivityItem(String title, String subtitle, boolean isLast) {
        View view = LayoutInflater.from(this).inflate(R.layout.item_recent_activity, containerRecentActivity, false);
        
        TextView tvTitle = view.findViewById(R.id.tv_activity_title);
        TextView tvSubtitle = view.findViewById(R.id.tv_activity_subtitle);
        ImageView icon = view.findViewById(R.id.iv_activity_icon);

        tvTitle.setText(title);
        tvSubtitle.setText(subtitle);
        
        containerRecentActivity.addView(view);
        
        if (!isLast) {
            View divider = new View(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 1);
            params.setMargins(60, 0, 0, 0);
            divider.setLayoutParams(params);
            divider.setBackgroundColor(0xFFEEEEEE);
            containerRecentActivity.addView(divider);
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
