package com.example.myhome;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_help); // Dùng chung layout đã tạo

        ImageView backBtn = findViewById(R.id.backBtn);
        LinearLayout btnLiveChat = findViewById(R.id.btnLiveChat);

        backBtn.setOnClickListener(v -> finish());

        // Mở màn hình chat khi nhấn vào Live Chat
        btnLiveChat.setOnClickListener(v -> {
            Intent intent = new Intent(HelpActivity.this, MessageDetailActivity.class);
            intent.putExtra("name", "Live Chat Support");
            startActivity(intent);
        });
    }
}
