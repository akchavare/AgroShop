package com.example.mydesign;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private List<Order> orderList;
    private Context context;

    public OrderAdapter(List<Order> orderList, Context context) {
        this.orderList = orderList;
        this.context = context;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_item, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        // Set order details
        holder.tvName.setText("Name: " + order.getName());
        holder.tvAddress.setText("Address: " + order.getDeliveryAddress());
        holder.tvPayment.setText("Payment: " + order.getPaymentMethod());
        holder.tvTotal.setText("Total: Rs. " + order.getTotalAmount());
        holder.tvQuantity.setText("Quantity: " + order.getQuantity());

        // Load product image using Glide
        Glide.with(context)
                .load(order.getProductImage())
                .into(holder.productImage);

        holder.btnTrackOrder.setOnClickListener(v -> {
            Intent intent = new Intent(context, TrackingActivity.class);
            intent.putExtra("orderStatus", order.getStatus());
            context.startActivity(intent);
        });

        // Handle Cancel Order Button Click
        holder.btnCancelOrder.setOnClickListener(v -> {
            new androidx.appcompat.app.AlertDialog.Builder(context)
                    .setTitle("Cancel Order")
                    .setMessage("Are you sure you want to cancel this order?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        // Remove from Firebase and RecyclerView
                        cancelOrder(order.getOrderId(), position);
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    // Method to remove the order from Firebase and RecyclerView
    private void cancelOrder(String orderId, int position) {
        DatabaseReference orderRef = FirebaseDatabase.getInstance()
                .getReference("Orders")
                .child(orderId);

        // Remove order from Firebase
        orderRef.removeValue().addOnSuccessListener(aVoid -> {
            // Remove from local list and update RecyclerView
            orderList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, orderList.size());
            Toast.makeText(context, "Order cancelled successfully", Toast.LENGTH_SHORT).show();
        }).addOnFailureListener(e -> {
            Toast.makeText(context, "Failed to cancel order", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAddress, tvPayment, tvTotal, tvQuantity;
        ImageView productImage;
        Button btnTrackOrder,btnCancelOrder;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.productName);
            tvAddress = itemView.findViewById(R.id.deliveryAddress);
            tvPayment = itemView.findViewById(R.id.paymentMethod);
            tvTotal = itemView.findViewById(R.id.totalAmount);
            tvQuantity = itemView.findViewById(R.id.productQuantity);
            productImage = itemView.findViewById(R.id.productImage);
            btnTrackOrder = itemView.findViewById(R.id.btnTrackOrder);
            btnCancelOrder = itemView.findViewById(R.id.btnCancelOrder);
        }
    }
}
