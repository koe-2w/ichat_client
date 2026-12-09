package com.example.myapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapters.MessageAdapter;
import com.example.myapplication.app.db.SqliteAdapter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;


public class ChatActivity extends AppCompatActivity {
    String user_id = "1ba342en2";
    String chat_id;
    String nick = "dw";
    MessageAdapter adapter;
    RecyclerView recyclerView;

    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    String savedPath = saveCompressedImage(this, uri);
                    Models.Message newMessage = new Models.Message(user_id, nick, savedPath, "12:11", "media");

                    new SqliteAdapter(this).AddMessage(newMessage, chat_id);
                    adapter.addMessage(newMessage);
                    recyclerView.scrollToPosition(adapter.getItemCount() - 1);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            //Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime()
            );
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String nickname = getIntent().getStringExtra("title");
        chat_id = getIntent().getStringExtra("chat_id");

        TextView titleText = findViewById(R.id.chatTitle);
        if (nickname != null) {
            titleText.setText(nickname);
        }

        ImageButton chatMenuBtn = findViewById(R.id.chatMenuBtn);
        chatMenuBtn.setOnClickListener(view -> {
            PopupMenu popupMenu = new PopupMenu(this, view);
            popupMenu.getMenuInflater().inflate(R.menu.drawer_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_leave) {
                    Toast.makeText(this, "You left chat", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });


        List<Models.Message> data = new SqliteAdapter(this).GetMessages(chat_id);
        Log.d("CATS", String.valueOf(data.size()));

        ImageButton chatBackBtn = findViewById(R.id.chatBackBtn);
        chatBackBtn.setOnClickListener(v -> {
            getOnBackPressedDispatcher().onBackPressed();
        });

        ImageButton chatAttachBtn = findViewById(R.id.chatAttachBtn);
        chatAttachBtn.setOnClickListener(view -> {
            pickMedia.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });

        recyclerView = findViewById(R.id.messagesListView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);

        recyclerView.setLayoutManager(layoutManager);
        adapter = new MessageAdapter(data, user_id);
        recyclerView.setAdapter(adapter);

        ImageButton sendBtn = findViewById(R.id.sendMessageBtn);
        TextView messageEditText = findViewById(R.id.messageEditText);

        sendBtn.setOnClickListener(v -> {
            String text = messageEditText.getText().toString().trim();
            if (!text.isEmpty()) {
                Models.Message newMessage = new Models.Message(user_id, nick, text, "12:22", "text");
                new SqliteAdapter(this).AddMessage(newMessage, chat_id);


                adapter.addMessage(newMessage);
                recyclerView.scrollToPosition(adapter.getItemCount() - 1);
                messageEditText.setText("");
            }
        });


    }

    public String saveCompressedImage(Context context, Uri uri) {
        try {
            InputStream inputStream = context.getContentResolver().openInputStream(uri);
            if (inputStream == null) return null;

            // Создаем уникальное имя файла
            String fileName = "chat_img_" + System.currentTimeMillis() + ".jpg";
            File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), fileName);

            FileOutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.close();
            inputStream.close();

            // Возвращаем абсолютный путь для записи в SQLite
            return file.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}