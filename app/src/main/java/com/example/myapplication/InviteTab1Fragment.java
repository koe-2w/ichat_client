package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.myapplication.Adapters.InviteAdapter;
import com.example.myapplication.app.db.SqliteAdapter;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;


public class InviteTab1Fragment extends Fragment {

    private String user_id;
    InviteAdapter adapter;


    public InviteTab1Fragment() {
        // Required empty public constructor
    }

    public static InviteTab1Fragment newInstance(String user_id) {
        InviteTab1Fragment inviteTab1Fragment = new InviteTab1Fragment();
        Bundle args = new Bundle();
        args.putString("user_id", user_id);
        inviteTab1Fragment.setArguments(args);
        return inviteTab1Fragment;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user_id = getArguments().getString("user_id");
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_invite_tab1, container, false);


        RecyclerView recyclerView = view.findViewById(R.id.Invitelist);
        List<Models.Invite> invites = new SqliteAdapter(requireContext()).GetInvites();

        adapter = new InviteAdapter(invites, user_id, new InviteAdapter.OnInviteActionListener() {
            @Override
            public void onInviteRemoveClick(Models.Invite item, int position) {
                Snackbar.make(recyclerView, "Invite from " + item.nick + " deleted", Snackbar.LENGTH_LONG)
                        .setAction("Cancel", undoView -> {
                            adapter.restoreInvite(item, position);
                        })
                        .show();
                adapter.removeInvite(position);
            }

            @Override
            public void onInviteAcceptClick(Models.Invite item, int position) {
                Toast.makeText(getContext(), "Invite from " + item.nick + " accepted", Toast.LENGTH_SHORT).show();
                adapter.removeInvite(position);

            }
        });


        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());

        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
        return view;
    }
}