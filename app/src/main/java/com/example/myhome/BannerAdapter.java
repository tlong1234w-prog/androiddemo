package com.example.myhome;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.ViewHolder> {

    private int[] images;

    // Constructor
    public BannerAdapter(int[] images) {
        this.images = images;
    }

    // ViewHolder (giữ view)
    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgBanner;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgBanner = itemView.findViewById(R.id.rvcbanner);
        }
    }

    // Tạo view (liên kết với item_banner.xml)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner, parent, false);
        return new ViewHolder(view);
    }

    // Gán dữ liệu (ảnh)
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.imgBanner.setImageResource(images[position]);
    }

    // Số lượng item
    @Override
    public int getItemCount() {
        return images.length;
    }
}
