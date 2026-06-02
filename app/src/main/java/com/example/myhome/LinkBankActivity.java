package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class LinkBankActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_link_bank);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnAddCard).setOnClickListener(v -> {
            // Chuyển sang màn hình thành công
            Intent intent = new Intent(this, PaymentSuccessActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
