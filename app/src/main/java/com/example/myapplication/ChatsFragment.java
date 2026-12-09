package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.myapplication.Adapters.ChatAdapter;
import com.example.myapplication.app.db.SqliteAdapter;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ChatsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ChatsFragment extends Fragment {

    private static final String ARG_PARAM1 = "user_id";
    private static final String ARG_PARAM2 = "nick";


    private String user_id;
    private String nick;

    public ChatsFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment BlankFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ChatsFragment newInstance(String param1, String param2) {
        ChatsFragment fragment = new ChatsFragment();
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
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_chat, container, false);
        List<Models.Chat> data = new SqliteAdapter(requireContext()).GetChats(user_id);

        RecyclerView recyclerView = view.findViewById(R.id.chatListRecycler);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());

        recyclerView.setLayoutManager(layoutManager);
        ChatAdapter adapter = new ChatAdapter(data, new ChatAdapter.OnChatActionListener() {
            @Override
            public void onChatItemClick(Models.Chat item, int position) {
                Intent intent = new Intent(getContext(), ChatActivity.class);

                intent.putExtra("title", item.title);
                intent.putExtra("chat_id", item.chat_id);
                startActivity(intent);
            }

            @Override
            public boolean onChatItemLongClick(Models.Chat item, int position) {

                return false;
            }
        });
        recyclerView.setAdapter(adapter);


        return view;
    }
}