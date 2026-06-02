package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myhome.adapter.MessageAdapter;
import com.example.myhome.model.Message;
import java.util.ArrayList;
import java.util.List;

public class MessageDetailActivity extends AppCompatActivity {

    private RecyclerView rvMessages;
    private MessageAdapter adapter;
    private List<Message> messageList;
    private TextView tvChatName;
    private ImageView backBtn, btnCall, ivAvatar, btnSend;
    private EditText etMessage;
    private int avatarResId;
    private List<String> apiCategories = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message_detail);

        // Ánh xạ View
        tvChatName = findViewById(R.id.tvChatName);
        backBtn = findViewById(R.id.backBtn);
        btnCall = findViewById(R.id.btnCall);
        ivAvatar = findViewById(R.id.ivAvatar);
        rvMessages = findViewById(R.id.rvMessages);
        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);

        // Nhận dữ liệu
        String name = getIntent().getStringExtra("name");
        avatarResId = getIntent().getIntExtra("avatar", R.drawable.logo);

        if (name != null) {
            tvChatName.setText(name);
        }
        ivAvatar.setImageResource(avatarResId);

        backBtn.setOnClickListener(v -> finish());

        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(MessageDetailActivity.this, CallingActivity.class);
            intent.putExtra("name", tvChatName.getText().toString());
            intent.putExtra("avatar", avatarResId);
            startActivity(intent);
        });

        setupMessages();

        // Xử lý gửi tin nhắn
        btnSend.setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                sendMessage(text);
                if ("AI Assistant".equals(name)) {
                    processAIResponse(text);
                }
            }
        });
    }

    private void setupMessages() {
        messageList = new ArrayList<>();
        String name = getIntent().getStringExtra("name");
        if ("AI Assistant".equals(name)) {
            messageList.add(new Message("Hello! I am your MyHome AI Assistant. 🏠\nHow can I help you today?", "Just now", false));
        } else {
            messageList.add(new Message("Hi sir", "01:20 pm", true));
            messageList.add(new Message("Hello\nDo you need something?", "01:40 pm", false));
        }
        adapter = new MessageAdapter(messageList);
        rvMessages.setLayoutManager(new LinearLayoutManager(this));
        rvMessages.setAdapter(adapter);
    }

    private void sendMessage(String text) {
        messageList.add(new Message(text, "Just now", true));
        adapter.notifyItemInserted(messageList.size() - 1);
        rvMessages.scrollToPosition(messageList.size() - 1);
        etMessage.setText("");
    }

    private void processAIResponse(String userText) {
        // Giả lập AI suy nghĩ trong 1 giây
        new Handler().postDelayed(() -> {
            String response;
            String input = userText.toLowerCase();

            if (input.contains("hello") || input.contains("hi")) {
                response = "Hello there! Nice to meet you. I'm ready to help you explore MyHome.";
            } else if (input.contains("shop") || input.contains("buy")) {
                response = "You can go to the Shop section to find the best coffee and drinks! ☕";
            } else if (input.contains("order")) {
                response = "To check your order, please go to the 'Orders' tab in the main menu.";
            } else if (input.contains("discount") || input.contains("promo")) {
                response = "We have many hot promotions today! Check out the 'Hot Promotion' section in Shop.";
            } else {
                response = "That's interesting! Tell me more about it, or ask me anything about our services.";
            }

            messageList.add(new Message(response, "Just now", false));
            adapter.notifyItemInserted(messageList.size() - 1);
            rvMessages.scrollToPosition(messageList.size() - 1);
        }, 1000);
    }
}
