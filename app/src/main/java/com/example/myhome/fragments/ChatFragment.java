package com.example.myhome.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myhome.MessageDetailActivity;
import com.example.myhome.R;
import com.example.myhome.adapter.ChatAdapter;
import com.example.myhome.model.Conversation;

import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {

    private RecyclerView rvPinned, rvAllMessages;
    private ChatAdapter pinnedAdapter, allMessagesAdapter;

    public ChatFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        rvPinned = view.findViewById(R.id.rvPinned);
        rvAllMessages = view.findViewById(R.id.rvAllMessages);

        setupRecyclerViews();

        return view;
    }

    private void setupRecyclerViews() {
        // Data mẫu cho Pinned
        List<Conversation> pinnedList = new ArrayList<>();
        // Thêm AI Assistant vào danh sách ghim
        pinnedList.add(new Conversation("AI Assistant", "Hello! I am your MyHome Assistant. How can I help you?", "Now", R.drawable.logo, true));
        pinnedList.add(new Conversation("Starbuck", "Hey! Check your tracking order", "10:12AM", R.drawable.starbuck, true));
        pinnedList.add(new Conversation("Brown", "Is typing...", "01:10PM", R.drawable.brown, true));

        // Data mẫu cho All Messages
        List<Conversation> allList = new ArrayList<>();
        allList.add(new Conversation("Amazon", "Voice Message", "02:00PM", R.drawable.amazon, false));
        allList.add(new Conversation("KOI", "Your got 2$ Coupon !", "02:22PM", R.drawable.koi, false));
        allList.add(new Conversation("Luna", "Yes Thank You!", "03:25PM", R.drawable.luna, false));
        allList.add(new Conversation("Tub Cafe", "Location: https://map.me/kjk281", "04:53PM", R.drawable.tube, false));
        allList.add(new Conversation("Morida", "Welcome To Morida Cafe", "05:10PM", R.drawable.elipse56, false));

        ChatAdapter.OnItemClickListener listener = conversation -> {
            Intent intent = new Intent(getContext(), MessageDetailActivity.class);
            intent.putExtra("name", conversation.getName());
            intent.putExtra("avatar", conversation.getAvatarRes());
            startActivity(intent);
        };

        pinnedAdapter = new ChatAdapter(pinnedList, listener);
        allMessagesAdapter = new ChatAdapter(allList, listener);

        rvPinned.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPinned.setAdapter(pinnedAdapter);

        rvAllMessages.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAllMessages.setAdapter(allMessagesAdapter);
    }
}
