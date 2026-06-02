package com.example.myhome;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.User;

public class Register extends AppCompatActivity {

    private static final String TAG = "Register";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        
        TextView sign_up = findViewById(R.id.sign_up);
        EditText emailID = findViewById(R.id.emailID);
        EditText password = findViewById(R.id.password);
        EditText confirmPassword = findViewById(R.id.confirmPassword);
        
        APICaller apiCaller = new APICaller(this);
        
        sign_up.setOnClickListener(view -> {
            String email = emailID.getText().toString().trim();
            String pass = password.getText().toString().trim();
            String confirm = confirmPassword.getText().toString().trim();
            
            if (email.isEmpty()) {
                Toast.makeText(Register.this, "Vui lòng nhập email", Toast.LENGTH_SHORT).show();
                return;
            }
            if (pass.isEmpty()) {
                Toast.makeText(Register.this, "Vui lòng nhập mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }
            if (confirm.isEmpty()) {
                Toast.makeText(Register.this, "Confirm password không để rỗng", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!pass.equals(confirm)) {
                Toast.makeText(Register.this, "Mật khẩu không khớp", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User();
            user.setEmailId(email);
            user.setPassword(pass);
            user.setUserName(email); 
            user.setFirstName("User"); 
            user.setLastName("New");   
            user.setActive(true);
            user.setId(0); 
            
            apiCaller.registerUser(user, new APICaller.OnRawResponse() {
                @Override
                public void onSuccess(String response) {
                    Toast.makeText(Register.this, "Đăng ký thành công! Hãy đăng nhập.", Toast.LENGTH_SHORT).show();
                    finish();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(Register.this, "Đăng ký thất bại: " + error, Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Error: " + error);
                }
            });
        });
    }
}
