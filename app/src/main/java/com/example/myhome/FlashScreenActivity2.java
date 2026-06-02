package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FlashScreenActivity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flash_screen2);

        Button btnNext = findViewById(R.id.btn_next);
        btnNext.setOnClickListener(v -> {
            startActivity(new Intent(FlashScreenActivity2.this, FlashScreenActivity3.class));
            finish();
        });
    }
}