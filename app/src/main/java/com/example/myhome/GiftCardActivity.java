package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class GiftCardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift_card);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Mở màn hình nhập mã thẻ
        findViewById(R.id.btnAddGiftCard).setOnClickListener(v -> {
            startActivity(new Intent(this, AddGiftCardActivity.class));
        });

        // Mở màn hình mua thẻ mới
        findViewById(R.id.btnBuyGiftCard).setOnClickListener(v -> {
            startActivity(new Intent(this, BuyGiftCardActivity.class));
        });
    }
}
