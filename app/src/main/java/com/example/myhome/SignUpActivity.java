package com.example.myhome;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class SignUpActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtAddress;
    CheckBox checkbox;
    MaterialButton btnSignup;
    ImageView btnBack;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        edtName = findViewById(R.id.edt_name);
        edtEmail = findViewById(R.id.edt_email);
        edtAddress = findViewById(R.id.edt_address);
        checkbox = findViewById(R.id.checkbox_terms);
        btnSignup = findViewById(R.id.btn_signup);
        btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                finish();
            });
        }
        if (btnSignup != null) {
            btnSignup.setOnClickListener(v -> {

                String name = edtName.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                String address = edtAddress.getText().toString().trim();
                if (TextUtils.isEmpty(name)) {
                    edtName.setError("Nhập tên");
                    return;
                }

                if (TextUtils.isEmpty(email)) {
                    edtEmail.setError("Nhập email");
                    return;
                }

                if (TextUtils.isEmpty(address)) {
                    edtAddress.setError("Nhập địa chỉ");
                    return;
                }

                if (!checkbox.isChecked()) {
                    Toast.makeText(this, "Bạn phải đồng ý điều khoản", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(SignUpActivity.this, VerifyActivity.class);
                startActivity(intent);
            });
        }
    }
}