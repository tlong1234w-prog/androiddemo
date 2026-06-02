package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddGiftCardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_gift_card);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        
        EditText etGiftCode = findViewById(R.id.etGiftCode);
        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
            String code = etGiftCode.getText().toString().trim();
            if (code.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập mã thẻ", Toast.LENGTH_SHORT).show();
                return;
            }
            // Mở màn hình thành công (tái sử dụng màn hình Balance Success)
            Intent intent = new Intent(this, BalanceSuccessActivity.class);
            intent.putExtra("added_amount", "100.00");
            startActivity(intent);
            finish();
        });
    }
}
