package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapters.UserListAdapter;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {
    List<Models.User> users = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        users.add(new Models.User("", "kirik"));
        users.add(new Models.User("d", "ki"));
        users.add(new Models.User("", "neo"));

        SearchView searchView = findViewById(R.id.searchView);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewSearch);
        TextView tvNoResults = findViewById(R.id.tvNoResults);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        List<Models.User> data = new ArrayList<>();

        UserListAdapter adapter = new UserListAdapter(data);
        recyclerView.setAdapter(adapter);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        searchView.requestFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.clearList();
                List<Models.User> users_ = GetUserByNick(query);
                for (int i = 0; i < users_.size(); ++i) {
                   // Log.d("CATS", "i = " + users_.get(i).nick);
                    adapter.addUserItem(users_.get(i));
                }

                if (users_.isEmpty()) {
                    recyclerView.setVisibility(View.GONE);
                    tvNoResults.setVisibility(View.VISIBLE);
                } else {
                    recyclerView.setVisibility(View.VISIBLE);
                    tvNoResults.setVisibility(View.GONE);
                }

                searchView.clearFocus();
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private List<Models.User> GetUserByNick(String patternSearch) {
        List<Models.User> filterUsers = new ArrayList<>();
        for (int i = 0; i < users.size(); ++i) {
            if (users.get(i).nick.contains(patternSearch)) {
                filterUsers.add(users.get(i));
            }
        }
        return filterUsers;
    }


}