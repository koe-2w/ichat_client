package com.example.myapplication.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Models;
import com.example.myapplication.R;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class UserListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<Models.User> data;

    public UserListAdapter(List<Models.User> data) {
        this.data = data;
    }


    @Override
    public int getItemViewType(int position) {
        return 0;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        View view = inflater.inflate(R.layout.user_item, parent, false);
        return new UserViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Models.User item = data.get(position);

        if (holder instanceof UserViewHolder) {
            ((UserViewHolder) holder).bind(item);
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    class UserViewHolder extends RecyclerView.ViewHolder {
        TextView nick;
        Button sendInviteBtn;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);

            nick = itemView.findViewById(R.id.tvUserNickname);
            sendInviteBtn = itemView.findViewById(R.id.sendInviteBtn);

            sendInviteBtn.setOnClickListener(v -> {
                sendInviteBtn.setText("Sent");
                sendInviteBtn.setEnabled(false);
                int currentPosition = getBindingAdapterPosition();
                Models.User user = data.get(currentPosition);
                if (currentPosition != RecyclerView.NO_POSITION) {
                    Snackbar.make(itemView, "Invite sent to " + nick.getText(), Snackbar.LENGTH_LONG)
                            .setAction("Cancel", undoView -> {
                                restoreUserItem(sendInviteBtn);
                            })
                            .show();
                }


            });
        }

        void bind(Models.User item) {
            nick.setText(item.nick);
        }

    }

    public void clearList() {
        data.clear();
        notifyDataSetChanged();
    }

    public void addUserItem(Models.User newUser) {
        data.add(newUser);
        notifyItemInserted(data.size() - 1);
    }

    public void restoreUserItem(Button button) {
        // Защита от выхода за границы списка, если успели удалить другие элементы
        button.setText("Invite");
        button.setEnabled(true);
    }




}
