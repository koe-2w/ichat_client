package com.example.myapplication.Adapters;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Models;
import com.example.myapplication.R;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class InviteAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_INCOMING = 0;
    private static final int TYPE_OUTGOING = 1;
    private final List<Models.Invite> data;
    private final OnInviteActionListener callback;
    private final String user_id;

    public InviteAdapter(List<Models.Invite> data, String user_id, OnInviteActionListener callback) {
        this.data = data;
        this.user_id = user_id;
        this.callback = callback;
    }

    public interface OnInviteActionListener {
        void onInviteRemoveClick(Models.Invite item, int position);
        void onInviteAcceptClick(Models.Invite item, int position);
    }

    @Override
    public int getItemViewType(int position) {
        Models.Invite item = data.get(position);
        // Замените item.isOutgoing на ваше условие из модели Models.Invite!
        return item.sender.equals(user_id) ? TYPE_OUTGOING : TYPE_INCOMING;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        View view = inflater.inflate(R.layout.invite_item, parent, false);
        if (viewType == TYPE_INCOMING) {
            return new IncomingViewHolder(view);
        }
        return new OutgoingViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Models.Invite item = data.get(position);

        if (holder instanceof OutgoingViewHolder) {
            ((OutgoingViewHolder) holder).bind(item);
        } else if (holder instanceof IncomingViewHolder) {
            ((IncomingViewHolder) holder).bind(item);
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    class OutgoingViewHolder extends RecyclerView.ViewHolder {
        TextView nick;
        ImageButton acceptInviteBtn;
        ImageButton cancelInviteBtn;

        OutgoingViewHolder(@NonNull View itemView) {
            super(itemView);

            nick = itemView.findViewById(R.id.inviteNick);
            acceptInviteBtn = itemView.findViewById(R.id.acceptInviteBtn);
            cancelInviteBtn = itemView.findViewById(R.id.cancelInviteBtn);

            cancelInviteBtn.setOnClickListener(v -> {

                int currentPosition = getBindingAdapterPosition();
                if (currentPosition != RecyclerView.NO_POSITION) {
                    callback.onInviteRemoveClick(data.get(currentPosition), currentPosition);
                }
            });
        }

        void bind(Models.Invite item) {
            nick.setText(item.nick);

            acceptInviteBtn.setVisibility(View.GONE);
        }

    }

    class IncomingViewHolder extends RecyclerView.ViewHolder {
        TextView nick;
        ImageButton acceptInviteBtn;
        ImageButton cancelInviteBtn;


        IncomingViewHolder(@NonNull View itemView) {
            super(itemView);

            nick = itemView.findViewById(R.id.inviteNick);
            acceptInviteBtn = itemView.findViewById(R.id.acceptInviteBtn);
            cancelInviteBtn = itemView.findViewById(R.id.cancelInviteBtn);

            acceptInviteBtn.setOnClickListener(v -> {
                int currentPosition = getBindingAdapterPosition();
                if (currentPosition != RecyclerView.NO_POSITION) {
                    callback.onInviteAcceptClick(data.get(currentPosition), currentPosition);
                }
            });

            cancelInviteBtn.setOnClickListener(v -> {
                int currentPosition = getBindingAdapterPosition();
                Models.Invite invite = data.get(currentPosition);
                if (currentPosition != RecyclerView.NO_POSITION) {
                    callback.onInviteRemoveClick(invite, currentPosition);

                }
            });


        }

        void bind(Models.Invite item) {
            nick.setText(item.nick);
        }
    }


    public void restoreInvite(Models.Invite item, int position) {
        // Защита от выхода за границы списка, если успели удалить другие элементы
        int targetPos = Math.min(Math.max(0, position), data.size());

        data.add(targetPos, item);
        notifyItemInserted(targetPos);
        notifyItemRangeChanged(targetPos, data.size() - targetPos);
    }

    public void removeInvite(int position) {
        // Проверяем, что позиция существует в списке
        if (position >= 0 && position < data.size()) {
            data.remove(position);

            notifyItemRemoved(position);
            notifyItemRangeChanged(position, data.size() - position);
        }
    }


    public void addInvite(Models.Invite newInvite) {
        data.add(newInvite);
        notifyItemInserted(data.size() - 1);
    }




}
