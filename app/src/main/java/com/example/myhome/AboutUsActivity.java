package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AboutUsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnPolicy).setOnClickListener(v -> {
            startActivity(new Intent(this, PolicyActivity.class));
        });

        findViewById(R.id.btnTerms).setOnClickListener(v -> {
            startActivity(new Intent(this, TermsActivity.class));
        });

        findViewById(R.id.btnAboutCompanyDetail).setOnClickListener(v -> {
            startActivity(new Intent(this, AboutCompanyActivity.class));
        });

        findViewById(R.id.btnFAQs).setOnClickListener(v -> {
            startActivity(new Intent(this, FAQsActivity.class));
        });
    }
}
