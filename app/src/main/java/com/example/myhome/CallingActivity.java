package com.example.myhome;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class CallingActivity extends AppCompatActivity {

    private TextView tvCallDuration;
    private ImageView btnEndCall, ivCallerAvatar;
    private int seconds = 0;
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calling);

        tvCallDuration = findViewById(R.id.tvCallDuration);
        btnEndCall = findViewById(R.id.btnEndCall);
        ivCallerAvatar = findViewById(R.id.ivCallerAvatar);
        TextView tvCallerName = findViewById(R.id.tvCallerName);

        // NHẬN TÊN VÀ LOGO TỪ ĐOẠN CHAT TRUYỀN SANG
        String name = getIntent().getStringExtra("name");
        int avatarResId = getIntent().getIntExtra("avatar", R.drawable.logo);

        if (name != null) {
            tvCallerName.setText(name);
        }
        
        // HIỂN THỊ LOGO CỦA CỬA HÀNG ĐANG GỌI
        ivCallerAvatar.setImageResource(avatarResId);

        btnEndCall.setOnClickListener(v -> finish());

        startTimer();
    }

    private void startTimer() {
        runnable = new Runnable() {
            @Override
            public void run() {
                int mins = seconds / 60;
                int secs = seconds % 60;
                String time = String.format(Locale.getDefault(), "%02d:%02d", mins, secs);
                tvCallDuration.setText(time);
                seconds++;
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(runnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
