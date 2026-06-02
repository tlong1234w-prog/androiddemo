package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class CreatePasswordActivity extends AppCompatActivity {

    private EditText edtPassword, edtConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_password);

        edtPassword = findViewById(R.id.edt_password);
        edtConfirm = findViewById(R.id.edt_confirm);
        TextView btnCreate = findViewById(R.id.btn_create);

        btnCreate.setOnClickListener(v -> {
            String pass = edtPassword.getText().toString().trim();
            String confirm = edtConfirm.getText().toString().trim();

            if (TextUtils.isEmpty(pass)) {
                edtPassword.setError("Nhập mật khẩu");
                return;
            }

            if (pass.length() < 8) {
                edtPassword.setError("Mật khẩu phải từ 8 ký tự trở lên");
                return;
            }

            if (TextUtils.isEmpty(confirm)) {
                edtConfirm.setError("Xác nhận mật khẩu");
                return;
            }

            if (!pass.equals(confirm)) {
                edtConfirm.setError("Mật khẩu không khớp");
                return;
            }

            Toast.makeText(this, "Tạo mật khẩu thành công!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(CreatePasswordActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}