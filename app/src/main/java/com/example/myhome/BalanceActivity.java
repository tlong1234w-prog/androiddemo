package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myhome.model.SessionManager;

public class BalanceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_balance);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Nút Top Up mở màn hình nạp tiền
        findViewById(R.id.btnTopUp).setOnClickListener(v -> {
            startActivity(new Intent(this, TopUpActivity.class));
        });

        TextView tvUserName = findViewById(R.id.tvUserName);
        if (SessionManager.userName != null) {
            tvUserName.setText(SessionManager.userName);
        }
    }
}
