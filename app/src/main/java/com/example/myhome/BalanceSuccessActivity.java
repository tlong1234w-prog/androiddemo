package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BalanceSuccessActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_balance_success);

        TextView tvAddedAmount = findViewById(R.id.tvAddedAmount);
        String amount = getIntent().getStringExtra("added_amount");
        if (amount != null) {
            tvAddedAmount.setText("+" + amount + ".00$");
        }

        findViewById(R.id.btnCheckBalance).setOnClickListener(v -> {
            // Quay lại màn hình Balance
            finish();
        });
    }
}
