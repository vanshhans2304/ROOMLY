package com.example.roomly;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.PaymentViewHolder> {

    private final List<Payment> payments;
    private final Context context;

    public PaymentAdapter(Context context, List<Payment> payments) {
        this.context = context;
        this.payments = payments;
    }

    @NonNull
    @Override
    public PaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_payment, parent, false);
        return new PaymentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaymentViewHolder holder, int position) {
        Payment payment = payments.get(position);
        holder.customer.setText(payment.getCustomerName());
        holder.room.setText(payment.getRoomName());
        holder.amount.setText(payment.getAmount());
        holder.dateTime.setText(payment.getDate() + " • " + payment.getTime());
        holder.status.setText(payment.getStatus());

        // Status styling
        String status = payment.getStatus();
        if ("Successfully".equalsIgnoreCase(status)) {
            holder.status.getBackground().setTint(0xFF4CAF50); // Green
        } else if ("Pending".equalsIgnoreCase(status)) {
            holder.status.getBackground().setTint(0xFFFF9800); // Orange
        } else if ("Cancel".equalsIgnoreCase(status)) {
            holder.status.getBackground().setTint(0xFFF44336); // Red
        }
    }

    @Override
    public int getItemCount() {
        return payments.size();
    }

    public static class PaymentViewHolder extends RecyclerView.ViewHolder {
        TextView customer, room, amount, dateTime, status;

        public PaymentViewHolder(@NonNull View itemView) {
            super(itemView);
            customer = itemView.findViewById(R.id.tv_payment_customer);
            room = itemView.findViewById(R.id.tv_payment_room);
            amount = itemView.findViewById(R.id.tv_payment_amount);
            dateTime = itemView.findViewById(R.id.tv_payment_date_time);
            status = itemView.findViewById(R.id.tv_payment_status);
        }
    }
}
