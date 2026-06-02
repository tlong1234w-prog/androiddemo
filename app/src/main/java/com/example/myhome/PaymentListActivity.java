package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_list);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        
        findViewById(R.id.btnAddBank).setOnClickListener(v -> {
            // Chuyển sang màn hình liên kết ngân hàng
            startActivity(new Intent(this, LinkBankActivity.class));
        });
    }
}
