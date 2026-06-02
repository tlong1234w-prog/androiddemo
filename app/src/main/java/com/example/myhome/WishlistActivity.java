package com.example.myhome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class WishlistActivity extends AppCompatActivity {

    private GridView gvWishlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        gvWishlist = findViewById(R.id.gvWishlist);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Mock data
        List<WishlistItem> items = new ArrayList<>();
        items.add(new WishlistItem("Mocha Frappe", "5.50$", "3.50$", "152 rating", R.drawable.img1));
        items.add(new WishlistItem("Ice Green Tea", "2.50$", "1.50$", "202 rating", R.drawable.img2));
        items.add(new WishlistItem("Hot Espresso", "3.20$", "2.20$", "83 rating", R.drawable.img3));
        items.add(new WishlistItem("Amakado Hot", "3.50$", "2.50$", "34 rating", R.drawable.koi));

        gvWishlist.setAdapter(new WishlistAdapter(items));
    }

    private static class WishlistItem {
        String name, oldPrice, newPrice, rating;
        int image;

        WishlistItem(String name, String oldPrice, String newPrice, String rating, int image) {
            this.name = name;
            this.oldPrice = oldPrice;
            this.newPrice = newPrice;
            this.rating = rating;
            this.image = image;
        }
    }

    private class WishlistAdapter extends BaseAdapter {
        private List<WishlistItem> list;

        WishlistAdapter(List<WishlistItem> list) {
            this.list = list;
        }

        @Override
        public int getCount() { return list.size(); }
        @Override
        public Object getItem(int i) { return list.get(i); }
        @Override
        public long getItemId(int i) { return i; }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(WishlistActivity.this).inflate(R.layout.item_wishlist, viewGroup, false);
            }
            WishlistItem item = list.get(i);
            ((TextView) view.findViewById(R.id.tvName)).setText(item.name);
            ((TextView) view.findViewById(R.id.tvOldPrice)).setText(item.oldPrice);
            ((TextView) view.findViewById(R.id.tvNewPrice)).setText(item.newPrice);
            ((TextView) view.findViewById(R.id.tvRatingCount)).setText(item.rating);
            ((ImageView) view.findViewById(R.id.ivProduct)).setImageResource(item.image);

            return view;
        }
    }
}
