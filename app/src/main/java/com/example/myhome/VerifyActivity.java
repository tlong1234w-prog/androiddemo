package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VerifyActivity extends AppCompatActivity {

    EditText otp1, otp2, otp3, otp4;
    LinearLayout btnVerify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify);
        otp1 = findViewById(R.id.otp1);
        otp2 = findViewById(R.id.otp2);
        otp3 = findViewById(R.id.otp3);
        otp4 = findViewById(R.id.otp4);
        btnVerify = findViewById(R.id.btn_verify);


        moveNext(otp1, otp2);
        moveNext(otp2, otp3);
        moveNext(otp3, otp4);
        btnVerify.setOnClickListener(v -> {
            String code = otp1.getText().toString()
                    + otp2.getText().toString()
                    + otp3.getText().toString()
                    + otp4.getText().toString();

            if (code.length() < 4) {
                Toast.makeText(this, "Nhập đủ 4 số OTP", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!code.equals("1234")) {
                Toast.makeText(this, "OTP sai", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(VerifyActivity.this, CreatePasswordActivity.class);
            startActivity(intent);
            finish(); // QUAN TRỌNG
        });
}
    private void moveNext(EditText current, EditText next) {
        current.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (current.getText().toString().length() == 1) {
                    next.requestFocus();
                }
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }
}