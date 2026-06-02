package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        viewPager2 = findViewById(R.id.viewpager2);
        TabLayout tabLayout = findViewById(R.id.tablayout);
        TabAdapter tabAdapter = new TabAdapter(this);

        viewPager2.setAdapter(tabAdapter);
        viewPager2.setUserInputEnabled(false);

        new TabLayoutMediator(tabLayout, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                switch (position){
                    case 0:
                        tab.setIcon(R.drawable.iconhome);
                        tab.setText("Home");
                        break;
                    case 1:
                        tab.setIcon(R.drawable.iconoders);
                        tab.setText("Orders");
                        break;
                    case 2:
                        tab.setIcon(R.drawable.iconchat);
                        tab.setText("Chat");
                        break;
                    case 3:
                        tab.setIcon(R.drawable.iconcart);
                        tab.setText("Cart");
                        break;
                    case 4:
                        tab.setIcon(R.drawable.iconprofile);
                        tab.setText("Profile");
                        break;
                }
            }
        }).attach();

        handleIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        if (intent != null) {
            int selectedTab = intent.getIntExtra("SELECTED_TAB", -1);
            if (selectedTab != -1) {
                viewPager2.setCurrentItem(selectedTab, false);
            }
        }
    }

    public ViewPager2 getViewPager2() {
        return viewPager2;
    }
}
