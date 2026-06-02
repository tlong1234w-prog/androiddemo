package com.example.myhome;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.Category;
import com.example.myhome.model.Product;
import com.google.android.material.tabs.TabLayout;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Shop extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shop);

        // --- 1. SETUP BANNER ---
        RecyclerView rcvBanner = findViewById(R.id.rcvBanner);
        int[] bannerImages = {R.drawable.img1, R.drawable.img2, R.drawable.img3};
        BannerAdapter bannerAdapter = new BannerAdapter(bannerImages);
        if (rcvBanner != null) {
            rcvBanner.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            rcvBanner.setAdapter(bannerAdapter);
        }

        // --- 2. SETUP TABS ---
        TabLayout tabLayout = findViewById(R.id.tablayout_shop);
        if (tabLayout != null) {
            tabLayout.addTab(tabLayout.newTab().setText("Home").setIcon(R.drawable.iconhome));
            tabLayout.addTab(tabLayout.newTab().setText("Orders").setIcon(R.drawable.iconoders));
            tabLayout.addTab(tabLayout.newTab().setText("Chat").setIcon(R.drawable.iconchat));
            tabLayout.addTab(tabLayout.newTab().setText("Cart").setIcon(R.drawable.iconcart));
            tabLayout.addTab(tabLayout.newTab().setText("Profile").setIcon(R.drawable.iconprofile));

            tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    Intent intent = new Intent(Shop.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent.putExtra("SELECTED_TAB", tab.getPosition());
                    startActivity(intent);
                    finish();
                }
                @Override public void onTabUnselected(TabLayout.Tab tab) {}
                @Override public void onTabReselected(TabLayout.Tab tab) {}
            });
        }

        // --- 3. BACK BUTTON ---
        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        // --- 4. LOAD API CATEGORIES ---
        LinearLayout categoryContainer = findViewById(R.id.categoryContainer);
        getCategory(new OnCategoryLoaded() {
            @Override
            public void onLoaded(List<Category> categoryList) {
                if (categoryContainer != null) {
                    categoryContainer.removeAllViews();
                    LayoutInflater inflater = LayoutInflater.from(Shop.this);
                    for (Category c : categoryList) {
                        View item = inflater.inflate(R.layout.item_category, categoryContainer, false);
                        ((TextView) item.findViewById(R.id.nameCategory)).setText(c.getCategory());
                        Bitmap bm = convertImage(c.getImageBase64());
                        if (bm != null) ((ImageView) item.findViewById(R.id.imgCategory)).setImageBitmap(bm);
                        categoryContainer.addView(item);
                    }
                }
            }
        });

        // --- 5. LOAD API PRODUCTS ---
        LinearLayout productContainer = findViewById(R.id.containerProducts);
        getProducts(new OnProductLoaded() {
            @Override
            public void onLoaded(List<Product> productList) {
                if (productContainer != null) {
                    productContainer.removeAllViews();
                    LayoutInflater inflater = LayoutInflater.from(Shop.this);
                    for (Product p : productList) {
                        View item = inflater.inflate(R.layout.item_product, productContainer, false);
                        ((TextView) item.findViewById(R.id.productname)).setText(p.getName());
                        ((TextView) item.findViewById(R.id.price)).setText(p.getPrice() + " đ");
                        Bitmap bm = convertImage(p.getImageBase64());
                        if (bm != null) ((ImageView) item.findViewById(R.id.imgProduct)).setImageBitmap(bm);

                        item.findViewById(R.id.btn_product).setOnClickListener(v -> {
                            Intent intent = new Intent(Shop.this, Detail.class);
                            intent.putExtra("selected product", (Serializable) p);
                            startActivity(intent);
                        });
                        productContainer.addView(item);
                    }
                }
            }
        });
    }

    // Helper functions
    private Bitmap convertImage(String base64) {
        if (base64 == null || base64.isEmpty()) return null;
        try {
            byte[] bytes = Base64.decode(base64, Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        } catch (Exception e) { return null; }
    }

    public interface OnCategoryLoaded { void onLoaded(List<Category> list); }
    public interface OnProductLoaded { void onLoaded(List<Product> list); }

    public void getCategory(OnCategoryLoaded callback) {
        new APICaller(this).getItems("/ProductCategory/GetAll", null, new APICaller.OnRawResponse() {
            @Override
            public void onSuccess(String res) {
                List<Category> list = new ArrayList<>();
                try {
                    JSONArray arr = new JSONArray(res);
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        String img = obj.isNull("image") ? "" : obj.getJSONObject("image").optString("image", "");
                        list.add(new Category(obj.getInt("id"), obj.optString("category", "Unknown"), "", img));
                    }
                    runOnUiThread(() -> callback.onLoaded(list));
                } catch (Exception e) { Log.e("SHOP", "Error: " + e.getMessage()); }
            }
            @Override public void onError(String err) { Log.e("SHOP", "Error: " + err); }
        });
    }

    public void getProducts(OnProductLoaded callback) {
        new APICaller(this).getItems("/products/getall", null, new APICaller.OnRawResponse() {
            @Override
            public void onSuccess(String res) {
                List<Product> list = new ArrayList<>();
                try {
                    JSONArray arr = new JSONArray(res);
                    for (int i = 0; i < arr.length(); i++) {
                        JSONObject obj = arr.getJSONObject(i);
                        String img = obj.isNull("image") ? "" : obj.getJSONObject("image").optString("image", "");
                        list.add(new Product(obj.getInt("id"), obj.optString("name", "Unknown"), "", obj.optString("price", "0"), 0, img));
                    }
                    runOnUiThread(() -> callback.onLoaded(list));
                } catch (Exception e) { Log.e("SHOP", "Error: " + e.getMessage()); }
            }
            @Override public void onError(String err) { Log.e("SHOP", "Error: " + err); }
        });
    }
}