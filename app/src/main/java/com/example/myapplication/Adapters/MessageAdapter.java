package com.example.myapplication.Adapters;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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

import com.bumptech.glide.Glide;
import com.example.myapplication.Models;
import com.example.myapplication.R;

import java.io.File;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_TEXT = 0;
    private static final int TYPE_IMAGE = 2;

    private final List<Models.Message> data;
    private final String currentUserId;

    public MessageAdapter(List<Models.Message> data, String currentUserId) {
        this.data = data;
        this.currentUserId = currentUserId;
    }

    @Override
    public int getItemViewType(int position) {
        Models.Message item = data.get(position);
        if (item.isImage()) {
            return TYPE_IMAGE;
        }
        return TYPE_TEXT;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_IMAGE) {
            View view = inflater.inflate(R.layout.image_message_item, parent, false);
            return new ImageViewHolder(view);
        } else {
            View view = inflater.inflate(R.layout.message_item, parent, false);
            return new TextViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Models.Message item = data.get(position);
        boolean isMe = this.currentUserId.equals(item.user_id);

        if (holder instanceof TextViewHolder) {
            ((TextViewHolder) holder).bind(item, isMe);
        } else if (holder instanceof ImageViewHolder) {
            ((ImageViewHolder) holder).bind(item, isMe);
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class TextViewHolder extends RecyclerView.ViewHolder {
        LinearLayout messageBubble;
        TextView messageText;
        TextView messageTime;

        TextViewHolder(@NonNull View itemView) {
            super(itemView);

            messageBubble = itemView.findViewById(R.id.messageBubble);
            messageText = itemView.findViewById(R.id.messageText);
            messageTime = itemView.findViewById(R.id.messageTime);
        }

        void bind(Models.Message item, boolean isMe) {
            messageText.setText(item.content);
            messageTime.setText(item.time);

            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) messageBubble.getLayoutParams();
            params.gravity = isMe ? android.view.Gravity.END : android.view.Gravity.START;
            messageBubble.setLayoutParams(params);

            messageText.requestLayout();
            messageBubble.requestLayout();
        }
    }

    static class ImageViewHolder extends RecyclerView.ViewHolder {
        FrameLayout imageBubble;
        ImageView imageView;
        FrameLayout downloadOverlay;
        ImageView downloadIcon;
        ProgressBar progressBar;
        TextView time;

        ImageViewHolder(@NonNull View itemView) {
            super(itemView);
            imageBubble = itemView.findViewById(R.id.imageBubble);
            imageView = itemView.findViewById(R.id.messageImageView);
            downloadOverlay = itemView.findViewById(R.id.downloadOverlay);
            downloadIcon = itemView.findViewById(R.id.downloadIcon);
            progressBar = itemView.findViewById(R.id.loadingProgressBar);
            time = itemView.findViewById(R.id.messageTime);

            // Задаем размер блока картинки ровно 70% от ширины экрана (минус внешние отступы 16dp)
            int screenWidth = itemView.getResources().getDisplayMetrics().widthPixels;
            float density = itemView.getResources().getDisplayMetrics().density;
            int imageSize = (int) (screenWidth * 0.70f) - (int) (16 * density);

            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) imageBubble.getLayoutParams();
            params.width = imageSize;
            params.height = imageSize; // Делаем квадрат 70%x70% (или можно задать другой коэффициент высоты)
            imageBubble.setLayoutParams(params);


            imageView.setOnClickListener(v -> {
                Drawable drawable = imageView.getDrawable();
                if (drawable != null) {
                    showFullscreenImage(v.getContext(), drawable);
                }
            });
        }

        void bind(Models.Message item, boolean isMe) {
            int targetGravity = isMe ? android.view.Gravity.END : android.view.Gravity.START;
            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) imageBubble.getLayoutParams();
            if (params.gravity != targetGravity) {
                params.gravity = targetGravity;
                imageBubble.setLayoutParams(params);
            }

            progressBar.setVisibility(View.GONE);
            downloadIcon.setVisibility(View.GONE);
            downloadOverlay.setVisibility(View.GONE);

            if (time != null) {
                time.setText(item.time);
            }

            File imgFile = new File(item.content);

            if (item.isImage() && item.content != null) {
                Glide.with(itemView.getContext())
                        .load(imgFile)
                        .into(imageView);
            }
            else {
                Glide.with(itemView.getContext()).clear(imageView);
            }


        }
    }

    public void addMessage(Models.Message newMessage) {
        data.add(newMessage);
        notifyItemInserted(data.size() - 1);
    }


    private static void showFullscreenImage(Context context, Drawable imageDrawable) {
        // Создаем диалог с полноэкранной темой без рамки
        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_fullscreen_image);

        ImageView fullscreenImage = dialog.findViewById(R.id.fullscreenImageView);

        Glide.with(context)
                .load(imageDrawable)
                .into(fullscreenImage);

      //  fullscreenImage.setImageDrawable(imageDrawable);
        fullscreenImage.setOnClickListener(v -> {
            dialog.dismiss();
            Glide.with(context).clear(fullscreenImage);
        } );
        

        dialog.show();
    }

}
