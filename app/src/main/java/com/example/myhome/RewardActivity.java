package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class RewardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Mở màn hình Earn Point
        findViewById(R.id.btnEarnReward).setOnClickListener(v -> {
            startActivity(new Intent(this, EarnPointActivity.class));
        });

        // Bạn có thể thêm xử lý cho btnRedeemHistory và btnHowToEarn nếu cần
    }
}
