package com.example.myapplication.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Models;
import com.example.myapplication.R;

import java.util.List;

public class ProfileAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final List<Models.Profile> profiles;
    private final OnProfileClickListener listener;

    public interface OnProfileClickListener {
        void onProfileClick(Models.Profile profile, int position);
        void onProfileLongClick(Models.Profile profile, int position);
    }

    public ProfileAdapter(List<Models.Profile> profiles, OnProfileClickListener listener) {
        this.profiles = profiles;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.profile_item, parent, false);
        return new ProfileViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Models.Profile item = profiles.get(position);

        if (holder instanceof ProfileViewHolder) {
            ((ProfileViewHolder) holder).bind(item, listener);
        }
    }

    @Override
    public int getItemCount() {
        return profiles.size();
    }

    public void updateProfiles(List<Models.Profile> newProfiles) {
        profiles.clear();
        profiles.addAll(newProfiles);
        notifyDataSetChanged();
    }

    static class ProfileViewHolder extends RecyclerView.ViewHolder {

        TextView nickname;

        ProfileViewHolder(@NonNull View itemView) {
            super(itemView);
            nickname = itemView.findViewById(R.id.tvProfileName);
        }

        void bind(Models.Profile item, OnProfileClickListener listener) {
            nickname.setText(item.nick);

            itemView.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && listener != null) {
                    listener.onProfileClick(item, pos);
                }
            });

            itemView.setOnLongClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && listener != null) {
                    listener.onProfileLongClick(item, pos);
                    return true;
                }
                return false;
            });
        }
    }

    public void refreshData(List<Models.Profile> newData) {
        profiles.clear();
        profiles.addAll(newData);

        notifyDataSetChanged();
    }
}