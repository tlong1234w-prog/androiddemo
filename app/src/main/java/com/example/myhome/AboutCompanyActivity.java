package com.example.myhome;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AboutCompanyActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_company_detail);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
