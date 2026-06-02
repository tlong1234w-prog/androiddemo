package com.example.myhome;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.myhome.fragments.CartFragment;
import com.example.myhome.fragments.ChatFragment;
import com.example.myhome.fragments.HomeFragment;
import com.example.myhome.fragments.OrdersFragment;
import com.example.myhome.fragments.ProfileFragment;

public class TabAdapter extends FragmentStateAdapter {
    public TabAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override
    public int getItemCount() {
        return 5;
    }
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 0:
                return new HomeFragment();
            case 1:
                return new OrdersFragment();
            case 2:
                return new ChatFragment();
            case 3:
                return new CartFragment();
            case 4:
                return new ProfileFragment();
            default:
                return new HomeFragment();
        }
    }
}
