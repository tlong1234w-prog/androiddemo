package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BuyGiftCardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buy_gift_card);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnBuyNow).setOnClickListener(v -> {
            // Mở màn hình thành công Gift Card
            Intent intent = new Intent(this, GiftCardSuccessActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
