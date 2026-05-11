package com.example.roomly;

import android.content.Context;
import com.example.roomly.R;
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

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private List<Room> rooms;
    private final Context context;
    private final OnRoomClickListener listener;
    private OnRemoveClickListener removeListener;

    public interface OnRoomClickListener {
        void onBookClick(Room room);
    }

    public interface OnRemoveClickListener {
        void onRemoveClick(Room room);
    }

    public RoomAdapter(Context context, List<Room> rooms, OnRoomClickListener listener) {
        this.context = context;
        this.rooms = rooms;
        this.listener = listener;
    }

    public void setOnRemoveClickListener(OnRemoveClickListener removeListener) {
        this.removeListener = removeListener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = rooms.get(position);
        holder.name.setText(room.getName());
        holder.price.setText(room.getPrice());
        holder.rating.setText(room.getRating());
        
        Glide.with(context)
                .load(room.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.image);

        holder.bookBtn.setOnClickListener(v -> listener.onBookClick(room));

        if (removeListener != null) {
            holder.removeBtn.setVisibility(View.VISIBLE);
            holder.removeBtn.setOnClickListener(v -> removeListener.onRemoveClick(room));
        } else {
            holder.removeBtn.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

    public void updateList(List<Room> newList) {
        this.rooms = newList;
        notifyDataSetChanged();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price, rating;
        MaterialButton bookBtn, removeBtn;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.room_image);
            name = itemView.findViewById(R.id.room_name);
            price = itemView.findViewById(R.id.room_price);
            rating = itemView.findViewById(R.id.room_rating);
            bookBtn = itemView.findViewById(R.id.btn_book_now);
            removeBtn = itemView.findViewById(R.id.btn_remove_wishlist);
        }
    }
}