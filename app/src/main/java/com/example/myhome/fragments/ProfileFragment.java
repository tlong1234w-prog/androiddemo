package com.example.myhome.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myhome.AboutUsActivity;
import com.example.myhome.AddressActivity;
import com.example.myhome.BalanceActivity;
import com.example.myhome.CafeFollowingActivity;
import com.example.myhome.ChangePasswordActivity;
import com.example.myhome.GiftCardActivity;
import com.example.myhome.InviteActivity;
import com.example.myhome.MyInformationActivity;
import com.example.myhome.NotificationActivity;
import com.example.myhome.PaymentListActivity;
import com.example.myhome.R;
import com.example.myhome.RewardActivity;
import com.example.myhome.SettingActivity;
import com.example.myhome.SignInActivity;
import com.example.myhome.WishlistActivity;
import com.example.myhome.model.SessionManager;

public class ProfileFragment extends Fragment {

    public ProfileFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Chào đúng tên người dùng
        TextView tvName = view.findViewById(R.id.tvProfileName);
        if (tvName != null) {
            tvName.setText(SessionManager.userName != null ? SessionManager.userName : "User");
        }

        // 2. Nút Chuông Thông báo
        View btnNoti = view.findViewById(R.id.btnNotification);
        if (btnNoti != null) btnNoti.setOnClickListener(v -> startActivity(new Intent(getActivity(), NotificationActivity.class)));

        // 3. Menu Ngang
        view.findViewById(R.id.btnBalance).setOnClickListener(v -> startActivity(new Intent(getActivity(), BalanceActivity.class)));
        view.findViewById(R.id.btnReward).setOnClickListener(v -> startActivity(new Intent(getActivity(), RewardActivity.class)));
        view.findViewById(R.id.btnInvite).setOnClickListener(v -> startActivity(new Intent(getActivity(), InviteActivity.class)));
        view.findViewById(R.id.btnGiftCard).setOnClickListener(v -> startActivity(new Intent(getActivity(), GiftCardActivity.class)));

        // 4. Danh sách Menu Dọc (Full 100% chức năng từ ảnh)
        view.findViewById(R.id.btnMyInfo).setOnClickListener(v -> startActivity(new Intent(getActivity(), MyInformationActivity.class)));
        view.findViewById(R.id.btnAddress).setOnClickListener(v -> startActivity(new Intent(getActivity(), AddressActivity.class)));
        view.findViewById(R.id.btnPayment).setOnClickListener(v -> startActivity(new Intent(getActivity(), PaymentListActivity.class)));
        view.findViewById(R.id.btnWishlist).setOnClickListener(v -> startActivity(new Intent(getActivity(), WishlistActivity.class)));
        view.findViewById(R.id.btnCafeFollowing).setOnClickListener(v -> startActivity(new Intent(getActivity(), CafeFollowingActivity.class)));
        view.findViewById(R.id.btnSetting).setOnClickListener(v -> startActivity(new Intent(getActivity(), SettingActivity.class)));
        view.findViewById(R.id.btnPassword).setOnClickListener(v -> startActivity(new Intent(getActivity(), ChangePasswordActivity.class)));
        view.findViewById(R.id.btnAboutCompany).setOnClickListener(v -> startActivity(new Intent(getActivity(), AboutUsActivity.class)));
        
        view.findViewById(R.id.btnRefund).setOnClickListener(v -> Toast.makeText(getContext(), "Chức năng Refund", Toast.LENGTH_SHORT).show());

        // 5. Đăng xuất
        view.findViewById(R.id.btnSignOut).setOnClickListener(v -> {
            SessionManager.clear();
            Intent intent = new Intent(getActivity(), SignInActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
