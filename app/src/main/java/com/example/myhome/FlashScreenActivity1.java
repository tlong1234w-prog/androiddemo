package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FlashScreenActivity1 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flash_screen1);

        Button btnNext = findViewById(R.id.btn_next);
        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                startActivity(new Intent(FlashScreenActivity1.this, FlashScreenActivity2.class));
                finish();
            });
        }
    }
}