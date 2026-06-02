package com.example.myhome;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class EarnPointActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_earn_point);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
