package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.SessionManager;

import org.json.JSONObject;

public class SignInActivity extends AppCompatActivity {

    private static final String TAG = "SignInActivity";

    private EditText email_id;
    private EditText password;
    private LinearLayout btn_login;
    private TextView signUp;
    private TextView forgotpw;

    private APICaller apiCaller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in);

        email_id = findViewById(R.id.emailId);
        password = findViewById(R.id.password);
        btn_login = findViewById(R.id.btn_login);
        signUp = findViewById(R.id.sign_up);
        forgotpw = findViewById(R.id.txt_forgot);

        apiCaller = new APICaller(this);

        forgotpw.setOnClickListener(v -> {
            startActivity(new Intent(SignInActivity.this, ForgotPasswordActivity.class));
        });

        signUp.setOnClickListener(v -> {
            startActivity(new Intent(SignInActivity.this, Register.class));
        });

        btn_login.setOnClickListener(view -> {

            String emailInput = email_id.getText().toString().trim();
            String passInput = password.getText().toString().trim();

            if (emailInput.isEmpty() || passInput.isEmpty()) {
                Toast.makeText(this,
                        "Vui lòng nhập Email và Mật khẩu",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            apiCaller.Login(emailInput, passInput, new APICaller.OnRawResponse() {

                @Override
                public void onSuccess(String response) {

                    try {
                        Log.e(TAG, "LOGIN RESPONSE: " + response);

                        JSONObject json = new JSONObject(response);

                        JSONObject data = null;
                        int id = -1;

                        // case 1: { data: {...} }
                        if (json.has("data") && !json.isNull("data")) {
                            data = json.getJSONObject("data");
                        }
                        // case 2: { user: {...} }
                        else if (json.has("user") && !json.isNull("user")) {
                            data = json.getJSONObject("user");
                        }

                        // lấy id
                        if (data != null) {
                            id = data.optInt("id", -1);
                        } else {
                            id = json.optInt("id", -1);
                        }

                        Log.e(TAG, "PARSED USER_ID = " + id);

                        if (id == -1) {
                            Toast.makeText(SignInActivity.this,
                                    "Không lấy được userId từ server",
                                    Toast.LENGTH_LONG).show();
                            return;
                        }

                        // SAVE SESSION
                        SessionManager.userId = id;
                        SessionManager.email = emailInput;
                        SessionManager.password = passInput;
                        
                        // Lấy tên hiển thị
                        if (data != null) {
                            String fName = data.optString("firstName", "");
                            String lName = data.optString("lastName", "");
                            if (!fName.isEmpty() || !lName.isEmpty()) {
                                SessionManager.userName = (fName + " " + lName).trim();
                            } else {
                                SessionManager.userName = data.optString("userName", "User");
                            }
                        }

                        Log.e(TAG, "SESSION USER_ID = " + SessionManager.userId);

                        Toast.makeText(SignInActivity.this,
                                "Đăng nhập thành công",
                                Toast.LENGTH_SHORT).show();

                        startActivity(new Intent(SignInActivity.this, MainActivity.class));
                        finish();

                    } catch (Exception e) {
                        Log.e(TAG, "LOGIN ERROR: " + e.getMessage());
                        Toast.makeText(SignInActivity.this,
                                "Lỗi xử lý dữ liệu server",
                                Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onError(String error) {
                    Log.e(TAG, "LOGIN FAIL: " + error);

                    if (error != null &&
                            (error.contains("401") || error.contains("403"))) {
                        Toast.makeText(SignInActivity.this,
                                "Sai tài khoản hoặc mật khẩu",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(SignInActivity.this,
                                "Lỗi kết nối: " + error,
                                Toast.LENGTH_SHORT).show();
                    }
                }
            });
        });
    }
}