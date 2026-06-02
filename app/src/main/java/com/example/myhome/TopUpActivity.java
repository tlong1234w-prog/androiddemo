package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TopUpActivity extends AppCompatActivity {

    private EditText etAmount;
    private RadioGroup rgPayment;
    private Button btnTopUpNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top_up);

        etAmount = findViewById(R.id.etAmount);
        rgPayment = findViewById(R.id.rgPayment);
        btnTopUpNow = findViewById(R.id.btnTopUpNow);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Xử lý các nút chọn số tiền nhanh
        int[] amountIds = {R.id.btn5, R.id.btn10, R.id.btn25, R.id.btn50, R.id.btn100};
        for (int id : amountIds) {
            TextView tvAmount = findViewById(id);
            if (tvAmount != null) {
                tvAmount.setOnClickListener(v -> {
                    String amount = tvAmount.getText().toString().replace("$", "");
                    etAmount.setText(amount);
                });
            }
        }

        btnTopUpNow.setOnClickListener(v -> {
            String amount = etAmount.getText().toString().trim();
            int selectedPaymentId = rgPayment.getCheckedRadioButtonId();

            if (amount.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số tiền", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedPaymentId == -1) {
                Toast.makeText(this, "Vui lòng chọn phương thức thanh toán", Toast.LENGTH_SHORT).show();
                return;
            }

            // Chuyển sang màn hình Success
            Intent intent = new Intent(this, BalanceSuccessActivity.class);
            intent.putExtra("added_amount", amount);
            startActivity(intent);
            finish();
        });
    }
}
