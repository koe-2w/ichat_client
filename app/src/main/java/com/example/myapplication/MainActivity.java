package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapters.ProfileAdapter;
import com.example.myapplication.app.db.SqliteAdapter;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    ProfileAdapter adapter;
    SqliteAdapter adapterSqlite;
    private final ActivityResultLauncher<Intent> createProfileLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK) {
                    adapter.refreshData(adapterSqlite.GetProfiles());
                }

            });
    private final ActivityResultLauncher<Intent> createMainLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_CANCELED) {
                    finish();
                }
            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        adapterSqlite = new SqliteAdapter(this);
        adapterSqlite.CreateTables();
        List<Models.Profile> profiles = adapterSqlite.GetProfiles();

        Models.Profile currentProfile = GetCurrentProfile(profiles);
        if (currentProfile != null) {
            adapterSqlite.set_value(currentProfile.user_id, currentProfile.nick);

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("user_id", currentProfile.user_id);
            intent.putExtra("nick", currentProfile.nick);

            createMainLauncher.launch(intent);
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        RecyclerView rvProfiles = findViewById(R.id.rvProfiles);
        rvProfiles.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new ProfileAdapter(profiles, new ProfileAdapter.OnProfileClickListener() {
            @Override
            public void onProfileClick(Models.Profile profile, int position) {
                adapterSqlite.set_value(profile.user_id, profile.nick);
                Log.d("CATS", profile.user_id);
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                intent.putExtra("user_id", profile.user_id);
                intent.putExtra("nick", profile.nick);

                createMainLauncher.launch(intent);
            }

            @Override
            public void onProfileLongClick(Models.Profile profile, int position) {
                new com.google.android.material.dialog.MaterialAlertDialogBuilder(MainActivity.this)
                        .setTitle("Delete profile")
                        .setMessage("Are you sure you want to delete \"" + profile.nick + "\"?")
                        .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                        .setPositiveButton("Delete", (dialog, which) -> {
                            // 1. Удаляем профиль из базы данных SQLite
                            new SqliteAdapter(MainActivity.this).deleteProfile(profile.user_id);

                            // 2. Удаляем из списка и плавно обновляем RecyclerView
                            profiles.remove(position);
                            adapter.notifyItemRemoved(position);
                            adapter.notifyItemRangeChanged(position, profiles.size());
                        })
                        .show();
            }
        });

        rvProfiles.setAdapter(adapter);

        Button btnAddProfile = findViewById(R.id.btnAddProfile);
        btnAddProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateProfileActivity.class);
            createProfileLauncher.launch(intent);
        });
    }

    private Models.Profile GetCurrentProfile(List<Models.Profile> profiles) {
        for (int i = 0; i < profiles.size(); ++i) {
            if (profiles.get(i).active == 0)
                continue;
            return profiles.get(i);
        }
        return null;
    }

}