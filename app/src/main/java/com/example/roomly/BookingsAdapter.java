package com.example.roomly;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BookingsAdapter extends RecyclerView.Adapter<BookingsAdapter.BookingViewHolder> {

    private List<Booking> bookings;
    private Context context;
    private OnBookingRemovedListener listener;

    public interface OnBookingRemovedListener {
        void onBookingRemoved(Booking booking);
    }

    public BookingsAdapter(Context context, List<Booking> bookings, OnBookingRemovedListener listener) {
        this.context = context;
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookings.get(position);
        holder.name.setText(booking.getRoomName());
        holder.price.setText(booking.getPrice());
        holder.customerName.setText("Guest: " + booking.getCustomerName());
        holder.guestCount.setText(booking.getGuestCount() + (booking.getGuestCount().equals("1") ? " Guest" : " Guests"));
        holder.date.setText(booking.getCheckInDate() + " - " + booking.getCheckOutDate());
        
        Glide.with(context)
                .load(booking.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.image);

        holder.removeBtn.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookingRemoved(booking);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price, date, customerName, guestCount;
        MaterialButton removeBtn;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.booking_image);
            name = itemView.findViewById(R.id.booking_room_name);
            price = itemView.findViewById(R.id.booking_price);
            date = itemView.findViewById(R.id.booking_date);
            customerName = itemView.findViewById(R.id.booking_customer_name);
            guestCount = itemView.findViewById(R.id.booking_guest_count);
            removeBtn = itemView.findViewById(R.id.btn_remove_booking);
        }
    }
}
