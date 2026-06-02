package com.example.myhome;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.SendMail;
import com.example.myhome.model.User;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Random;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText emailIdEditText;
    private TextView btnForgot;
    private ImageView btnBack;
    private APICaller apiCaller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);

        // Khởi tạo các thành phần giao diện
        apiCaller = new APICaller(this);
        emailIdEditText = findViewById(R.id.emailId);
        btnForgot = findViewById(R.id.sub);
        btnBack = findViewById(R.id.btn_back);

        // Xử lý nút quay lại
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Xử lý nút gửi mật khẩu
        btnForgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = emailIdEditText.getText().toString().trim();

                if (email.isEmpty()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Vui lòng nhập Email!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Email không hợp lệ!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 1. Tìm user theo Email
                apiCaller.getItems("/user/find/" + email, null, new APICaller.OnRawResponse() {
                    @Override
                    public void onSuccess(String response) {
                        try {
                            JSONObject json = new JSONObject(response);
                            int iduser = json.getInt("id");
                            String newPassword = generateRandomPassword(6);

                            // Chuẩn bị object User để update
                            User user_update = new User();
                            user_update.setId(iduser);
                            user_update.setEmailId(email);
                            user_update.setPassword(newPassword);
                            user_update.setLastName(json.getString("lastName"));
                            user_update.setFirstName(json.getString("firstName"));
                            user_update.setUserName(json.getString("userName"));

                            // 2. Cập nhật mật khẩu mới lên Server
                            apiCaller.updateUser(user_update, new APICaller.OnRawResponse() {
                                @Override
                                public void onSuccess(String response) {
                                    // 3. Gửi email thông báo mật khẩu mới
                                    SendMail.sendEmail(email, newPassword);
                                    Toast.makeText(ForgotPasswordActivity.this, "Mật khẩu mới đã được gửi qua email!",
                                            Toast.LENGTH_LONG).show();
                                    finish(); // Đóng màn hình sau khi thành công
                                }

                                @Override
                                public void onError(String error) {
                                    Toast.makeText(ForgotPasswordActivity.this, "Không thể cập nhật mật khẩu. Thử lại sau!",
                                            Toast.LENGTH_SHORT).show();
                                }
                            });

                        } catch (JSONException e) {
                            Toast.makeText(ForgotPasswordActivity.this, "Lỗi xử lý dữ liệu hệ thống!",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(ForgotPasswordActivity.this, "Email này chưa được đăng ký!",
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    public static String generateRandomPassword(int length) {
        String chars = "0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}