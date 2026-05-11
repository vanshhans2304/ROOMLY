package com.example.roomly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ManageRoomsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private RoomAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_rooms);

        dbHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.rv_manage_rooms);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.btn_back_rooms).setOnClickListener(v -> finish());
        findViewById(R.id.fab_add_room).setOnClickListener(v -> Toast.makeText(this, "Add Room Clicked", Toast.LENGTH_SHORT).show());

        loadRooms();
    }

    private void loadRooms() {
        List<Room> rooms = dbHelper.getAllRooms();
        adapter = new RoomAdapter(rooms);
        recyclerView.setAdapter(adapter);
    }

    private class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {
        private List<Room> roomList;

        RoomAdapter(List<Room> roomList) {
            this.roomList = roomList;
        }

        @NonNull
        @Override
        public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manage_room, parent, false);
            return new RoomViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
            Room room = roomList.get(position);
            holder.tvName.setText(room.getName());
            holder.tvPrice.setText(room.getPrice());
            holder.tvRating.setText("⭐ " + room.getRating());
            Glide.with(ManageRoomsActivity.this).load(room.getImageUrl()).into(holder.ivRoom);

            holder.btnEdit.setOnClickListener(v -> Toast.makeText(ManageRoomsActivity.this, "Edit: " + room.getName(), Toast.LENGTH_SHORT).show());
            holder.btnDelete.setOnClickListener(v -> Toast.makeText(ManageRoomsActivity.this, "Delete: " + room.getName(), Toast.LENGTH_SHORT).show());
        }

        @Override
        public int getItemCount() {
            return roomList.size();
        }

        class RoomViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvPrice, tvRating;
            ImageView ivRoom;
            ImageButton btnEdit, btnDelete;

            RoomViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_manage_room_name);
                tvPrice = itemView.findViewById(R.id.tv_manage_room_price);
                tvRating = itemView.findViewById(R.id.tv_manage_room_rating);
                ivRoom = itemView.findViewById(R.id.iv_manage_room_image);
                btnEdit = itemView.findViewById(R.id.btn_edit_room);
                btnDelete = itemView.findViewById(R.id.btn_delete_room);
            }
        }
    }
}
