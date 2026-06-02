package com.example.myhome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NotificationActivity extends AppCompatActivity {

    private RecyclerView rvNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        rvNotifications = findViewById(R.id.rvNotifications);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        rvNotifications.setLayoutManager(new LinearLayoutManager(this));

        // Mock data
        List<NotificationItem> items = new ArrayList<>();
        items.add(new NotificationItem("Lorem Ipsum is simply dummy text of the printing and typesetting.", "10:20 AM", R.drawable.starbuck));
        items.add(new NotificationItem("Lorem Ipsum is simply dummy text of the printing and typesetting.", "10:20 AM", R.drawable.brown));
        items.add(new NotificationItem("Lorem Ipsum is simply dummy text of the printing and typesetting.", "10:20 AM", R.drawable.luna));

        rvNotifications.setAdapter(new NotificationAdapter(items));
    }

    private static class NotificationItem {
        String content, time;
        int icon;

        NotificationItem(String content, String time, int icon) {
            this.content = content;
            this.time = time;
            this.icon = icon;
        }
    }

    private class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {
        private List<NotificationItem> list;

        NotificationAdapter(List<NotificationItem> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notification, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            NotificationItem item = list.get(position);
            holder.tvContent.setText(item.content);
            holder.tvTime.setText(item.time);
            holder.ivIcon.setImageResource(item.icon);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvContent, tvTime;
            ImageView ivIcon;

            ViewHolder(View itemView) {
                super(itemView);
                tvContent = itemView.findViewById(R.id.tvNotiContent);
                tvTime = itemView.findViewById(R.id.tvNotiTime);
                ivIcon = itemView.findViewById(R.id.ivNotiIcon);
            }
        }
    }
}
