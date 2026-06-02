package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.SessionManager;

import org.json.JSONObject;

public class ChangePasswordActivity extends AppCompatActivity {

    private EditText etCurrent, etNew, etConfirm;
    private APICaller apiCaller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        apiCaller = new APICaller(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        
        etCurrent = findViewById(R.id.etCurrentPassword);
        etNew = findViewById(R.id.etNewPassword);
        etConfirm = findViewById(R.id.etConfirmPassword);
        Button btnUpdate = findViewById(R.id.btnUpdatePassword);

        btnUpdate.setOnClickListener(v -> {
            String currentPw = etCurrent.getText().toString().trim();
            String newPw = etNew.getText().toString().trim();
            String confirmPw = etConfirm.getText().toString().trim();

            if (currentPw.isEmpty() || newPw.isEmpty() || confirmPw.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            // 1. Kiểm tra mật khẩu cũ (So với mật khẩu trong session)
            if (!currentPw.equals(SessionManager.password)) {
                Toast.makeText(this, "Mật khẩu hiện tại không chính xác", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPw.equals(confirmPw)) {
                Toast.makeText(this, "Mật khẩu xác nhận không khớp", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPw.equals(currentPw)) {
                Toast.makeText(this, "Mật khẩu mới phải khác mật khẩu cũ", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Gọi API để cập nhật lên Server
            updatePasswordOnServer(newPw);
        });

        findViewById(R.id.btnForgotPassword).setOnClickListener(v -> {
            startActivity(new Intent(this, ForgotPasswordActivity.class));
        });
    }

    private void updatePasswordOnServer(String newPassword) {
        try {
            // Chuẩn bị dữ liệu gửi đi (Dựa trên cấu trúc API của bạn)
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("id", SessionManager.userId);
            jsonBody.put("password", newPassword);
            // Lưu ý: Nếu server yêu cầu gửi cả email/username thì thêm vào đây
            jsonBody.put("emailId", SessionManager.email);

            apiCaller.putData("/user/update", jsonBody, new APICaller.OnRawResponse() {
                @Override
                public void onSuccess(String response) {
                    // 3. Cập nhật thành công
                    SessionManager.password = newPassword; // Cập nhật local
                    Toast.makeText(ChangePasswordActivity.this, "Đổi mật khẩu thành công! Vui lòng đăng nhập lại.", Toast.LENGTH_LONG).show();
                    
                    // Đăng xuất để bảo mật
                    SessionManager.clear();
                    Intent intent = new Intent(ChangePasswordActivity.this, SignInActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onError(String error) {
                    Log.e("ChangePassword", "Error: " + error);
                    Toast.makeText(ChangePasswordActivity.this, "Lỗi kết nối Server: " + error, Toast.LENGTH_SHORT).show();
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi xử lý dữ liệu", Toast.LENGTH_SHORT).show();
        }
    }
}
