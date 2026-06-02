package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FlashScreenActivity3 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flash_screen3);

        Button btn_next = findViewById(R.id.btn_next);
        btn_next.setOnClickListener(v -> {

            startActivity(new Intent(this, SignInActivity.class));
            finish();
        });
    }
}