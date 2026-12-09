package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.myapplication.app.db.SqliteAdapter;


public class ProfileFragment extends Fragment {

    private static final String ARG_PARAM1 = "user_id";
    private static final String ARG_PARAM2 = "nick";

    private String user_id;
    private String nick;

    public ProfileFragment() {
        // Required empty public constructor
    }


    public static ProfileFragment newInstance(String param1, String param2) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user_id = getArguments().getString(ARG_PARAM1);
            nick = getArguments().getString(ARG_PARAM2);

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView textViewUserId = view.findViewById(R.id.profileUserId);
        TextView textViewNick = view.findViewById(R.id.profileNickname);

        textViewUserId.setText(user_id);
        textViewNick.setText(nick);

        Button logoutBtn = view.findViewById(R.id.logoutButton);
        logoutBtn.setOnClickListener(v -> {
            new SqliteAdapter(view.getContext()).Logout();
            requireActivity().setResult(Activity.RESULT_FIRST_USER);
            requireActivity().finish();
        });

        return view;
    }
}