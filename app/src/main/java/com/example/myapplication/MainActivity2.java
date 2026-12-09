package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.tabs.TabLayout;

public class MainActivity2 extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String user_id = getIntent().getStringExtra("user_id");
        String nick = getIntent().getStringExtra("nick");

        TabLayout navigationView = findViewById(R.id.bottom_navigation);
        navigationView.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        getSupportFragmentManager().beginTransaction().replace(R.id.main_frame_layout, ChatsFragment.newInstance(user_id, nick)).commit();
                        break;
                    case 1:
                        getSupportFragmentManager().beginTransaction().replace(R.id.main_frame_layout, InvitesFragment.newInstance(user_id, nick)).commit();
                        break;
                    case 2:
                        getSupportFragmentManager().beginTransaction().replace(R.id.main_frame_layout, ProfileFragment.newInstance(user_id, nick)).commit();
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        TabLayout.Tab tab = navigationView.getTabAt(0);
        if (tab != null) {
            tab.select();
        }
        showTabContent(0, user_id, nick);
    }

    private void showTabContent(int position, String user_id, String nick) {
        if (position == 0) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main_frame_layout, ChatsFragment.newInstance(user_id, nick))
                    .commit();
        } else if (position == 1) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main_frame_layout, InvitesFragment.newInstance(user_id, nick))
                    .commit();
        }
        else if (position == 2) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main_frame_layout, ProfileFragment.newInstance(user_id, nick))
                    .commit();
        }
    }


}