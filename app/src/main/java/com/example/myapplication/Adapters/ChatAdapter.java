package com.example.myapplication.Adapters;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Models;
import com.example.myapplication.R;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<Models.Chat> data;
    private final OnChatActionListener callback;

    public interface OnChatActionListener {
        void onChatItemClick(Models.Chat item, int position);
        boolean onChatItemLongClick(Models.Chat item, int position);
    }

    public ChatAdapter(List<Models.Chat> data, OnChatActionListener callback) {
        this.data = data;
        this.callback = callback;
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
        View view = inflater.inflate(R.layout.chat_item, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Models.Chat item = data.get(position);

        if (holder instanceof ChatViewHolder) {
            ((ChatViewHolder) holder).bind(item);
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    class ChatViewHolder extends RecyclerView.ViewHolder {
        TextView message;
        TextView title;

        ChatViewHolder(@NonNull View itemView) {
            super(itemView);

            message = itemView.findViewById(R.id.message);
            title = itemView.findViewById(R.id.title);
        }

        void bind(Models.Chat item) {
            message.setText(item.message);
            title.setText(item.title);

            itemView.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && callback != null) {
                    callback.onChatItemClick(item, pos);
                }
            });

            itemView.setOnLongClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && callback != null) {
                    callback.onChatItemLongClick(item, pos);
                    return true;
                }
                return false;
            });
        }
    }



}
