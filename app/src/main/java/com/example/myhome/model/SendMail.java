package com.example.myhome.model;

import android.util.Log;
import android.util.Patterns;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class SendMail {
    private static final String RESEND_API_KEY = "re_HHH1jP17_4FW7Wk7EhSrweoSfMWrp6fcn";

    private static final String FROM_EMAIL = "onboarding@resend.dev";

    public static void sendEmail(String toEmailRaw, String password) {
        new Thread(() -> {
            OkHttpClient client = new OkHttpClient();
            String toEmail = toEmailRaw.trim();

            if (!Patterns.EMAIL_ADDRESS.matcher(toEmail).matches()) {
                Log.e("ResendMail", "Email không hợp lệ: " + toEmail);
                return;
            }

            try {
                JSONObject jsonBody = new JSONObject();
                jsonBody.put("from", FROM_EMAIL);
                jsonBody.put("to", toEmail);
                jsonBody.put("subject", "Mật khẩu mới từ MyHome");
                jsonBody.put("text", "Mật khẩu mới của bạn là: " + password);

                MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
                RequestBody body = RequestBody.create(jsonBody.toString(), mediaType);

                Request request = new Request.Builder()
                        .url("https://api.resend.com/emails")
                        .post(body)
                        .addHeader("Authorization", "Bearer " + RESEND_API_KEY)
                        .addHeader("Content-Type", "application/json")
                        .build();

                try (Response response = client.newCall(request).execute()) {
                    if (response.isSuccessful()) {
                        Log.d("ResendMail", "Gửi email thành công tới: " + toEmail);
                    } else {
                        String errorMsg = response.body() != null ? response.body().string() : "Không có nội dung lỗi";
                        Log.e("ResendMail", "Lỗi API Resend (" + response.code() + "): " + errorMsg);
                    }
                }
            } catch (JSONException | IOException e) {
                Log.e("ResendMail", "Lỗi hệ thống khi gửi mail: " + e.getMessage());
            }
        }).start();
    }
}
