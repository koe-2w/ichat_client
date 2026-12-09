package com.example.myapplication.app.db;

import static android.database.sqlite.SQLiteDatabase.openOrCreateDatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.myapplication.app.Config;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.example.myapplication.Models;

public class SqliteAdapter {
    static String currentName = null;
    static String user_id = null;
    Context context;

    public SqliteAdapter(Context context) {
        this.context = context;
    }

    public void set_value(String user_id_, String nick) {
        user_id = user_id_;
        currentName = user_id_ + ".db";
        SQLiteDatabase db = context.openOrCreateDatabase(currentName, Context.MODE_PRIVATE, null);

        String[] statements = Query.script.split(";");
        for (String sql : statements) {
            if (!sql.trim().isEmpty()) {
                db.execSQL(sql.trim());
            }
        }
        SetProfile(user_id_);
       // GenerateFakeChat(db, user_id_, nick);

        db.close();
    }

    public void deleteProfile(String user_id) {
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);
        Object[] args = new Object[]{user_id};
        db.execSQL(Query.delete_profile, args);
        db.close();
    }

    private void SetProfile(String user_id) {
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);
        Object[] args = new Object[]{1, user_id};
        db.execSQL(Query.update_active, args);
        db.close();
    }

    private void addData(SQLiteDatabase db, List<ContentValues> values, String tableName) {
        for (int i = 0; i < 5; ++i) {
            long newRowId = db.insert(tableName, null, values.get(i));

            if (newRowId != -1) {

            }
        }
    }

    private void addData(SQLiteDatabase db, ContentValues values, String tableName) {
        long newRowId = db.insert(tableName, null, values);

        if (newRowId != -1) {
            Log.d("CATS", "dw");
        }

    }

    public void CreateTables() {
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);

        db.execSQL(Query.createProfiles);


        //db.execSQL(Query.clean_chats);
       // db.execSQL(Query.clean_user_chats);
        //db.execSQL(Query.clean_messages);

//        String id = UUID.randomUUID().toString();
//        ContentValues chat = new ContentValues();
//        chat.put("chat_id", id);
//        chat.put("title", "tst1");
//        chat.put("type", "direct");
//
//


        db.close();
    }

    public List<Models.Profile> GetProfiles() {
        List<Models.Profile> profileList = new ArrayList<>();
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);

        try (Cursor cursor = db.rawQuery(Query.get_profiles, null)) {
            int idxUserId = cursor.getColumnIndexOrThrow("user_id");
            int idxNick = cursor.getColumnIndexOrThrow("nick");
            int idxKey = cursor.getColumnIndexOrThrow("key");
            int idxActive = cursor.getColumnIndexOrThrow("active");

            while (cursor.moveToNext()) {
                Models.Profile profile = new Models.Profile(
                        cursor.getString(idxUserId),
                        cursor.getString(idxNick),
                        cursor.getString(idxKey),
                        cursor.getInt(idxActive)
                );
                profileList.add(profile);
            }
        }

        db.close();
        return profileList;
    }

    public List<Models.Chat> GetChats(String user_id) {
        List<Models.Chat> chatList = new ArrayList<>();
        SQLiteDatabase db = context.openOrCreateDatabase(currentName, Context.MODE_PRIVATE, null);
        String[] args = new String[]{user_id};

        try (Cursor cursor = db.rawQuery(Query.get_chats, args)) {
            int idxChatId = cursor.getColumnIndexOrThrow("chat_id");
            int idxTitle = cursor.getColumnIndexOrThrow("title");
           // int idxType = cursor.getColumnIndexOrThrow("type");
            int idxMessage = cursor.getColumnIndexOrThrow("message");

            while (cursor.moveToNext()) {
                String message = cursor.isNull(idxMessage) ? "Empty": cursor.getString(idxMessage);

                Models.Chat chat = new Models.Chat(
                        cursor.getString(idxChatId),
                        cursor.getString(idxTitle),
                        message
                );
                chatList.add(chat);
            }
        }

        db.close();
        return chatList;
    }

    public void Logout() {
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);
        Object[] args = new Object[]{0, user_id};
        db.execSQL(Query.update_active, args);

        db.close();
    }

    public void AddProfile(Models.Profile profile) {
        SQLiteDatabase db = context.openOrCreateDatabase("profiles.db", Context.MODE_PRIVATE, null);
        ContentValues values = new ContentValues();
        values.put("user_id", profile.user_id);
        values.put("nick", profile.nick);
        values.put("key", profile.key);
        values.put("active", 0);

        addData(db, values, "profiles");
        db.close();
    }

    public void AddMessage(Models.Message message, String chat_id) {
        SQLiteDatabase db = context.openOrCreateDatabase(currentName, Context.MODE_PRIVATE, null);
        String messageId = UUID.randomUUID().toString();

        ContentValues values = new ContentValues();
        values.put("message_id", messageId);
        values.put("chat_id", chat_id);
        values.put("user_id", message.user_id);
        values.put("message", message.content);
        values.put("time", message.time);
        values.put("type", message.type);

        addData(db, values, "messages");
        db.close();

    }
    public List<Models.Message> GetMessages(String chat_id) {
        List<Models.Message> messagesList = new ArrayList<>();
        SQLiteDatabase db = context.openOrCreateDatabase(currentName, Context.MODE_PRIVATE, null);
        String[] args = new String[]{chat_id};

        try (Cursor cursor = db.rawQuery(Query.get_messages, args)) {
            int idxMessageId = cursor.getColumnIndexOrThrow("message_id");
            int idxChatId = cursor.getColumnIndexOrThrow("chat_id");
            int idxUserId = cursor.getColumnIndexOrThrow("user_id");
            int idxType = cursor.getColumnIndexOrThrow("type");
            int idxMessage = cursor.getColumnIndexOrThrow("message");
            int idxTime = cursor.getColumnIndexOrThrow("time");
            int idxNick = cursor.getColumnIndexOrThrow("nick");

            while (cursor.moveToNext()) {
                Models.Message message = new Models.Message(
                    cursor.getString(idxUserId),
                    cursor.getString(idxNick),
                    cursor.getString(idxMessage),
                    cursor.getString(idxTime),
                        cursor.getString(idxType)
                );
                messagesList.add(message);
            }
        }

        db.close();

        return messagesList;
    }

    private void GenerateFakeChat(SQLiteDatabase db, String user_id, String nick) {
        ContentValues chats = new ContentValues();
        String chat_id = UUID.randomUUID().toString();
        chats.put("chat_id", chat_id);
        chats.put("title", "test_chat");
        chats.put("type", "direct");

        ContentValues user_chats = new ContentValues();
        user_chats.put("chat_id", chat_id);
        user_chats.put("user_id", "4322");
        user_chats.put("nick", "tigr");
        user_chats.put("owner", 1);

        ContentValues user_chats1 = new ContentValues();
        user_chats1.put("chat_id", chat_id);
        user_chats1.put("user_id", user_id);
        user_chats1.put("nick", nick);
        user_chats1.put("owner", 1);

        addData(db, chats, "chats");
        addData(db, user_chats, "user_chats");
        addData(db, user_chats1, "user_chats");

        db.close();
    }


    public List<Models.Invite> GetInvites() {
        List<Models.Invite> invitesList = new ArrayList<>();
        SQLiteDatabase db = context.openOrCreateDatabase(currentName, Context.MODE_PRIVATE, null);

        try (Cursor cursor = db.rawQuery(Query.get_invites, null)) {

            // Получаем индексы колонок один раз до цикла
            int idxInviteId = cursor.getColumnIndexOrThrow("invite_id");
            int idxChatId = cursor.getColumnIndexOrThrow("chat_id");
            int idxSender = cursor.getColumnIndexOrThrow("sender");
            int idxReceiver = cursor.getColumnIndexOrThrow("receiver");
            int idxNick = cursor.getColumnIndexOrThrow("nick");
            int idxTitle = cursor.getColumnIndexOrThrow("title");
            int idxType = cursor.getColumnIndexOrThrow("type");

            // Перебираем все строки по очереди
            while (cursor.moveToNext()) {
                Models.Invite invite = new Models.Invite(
                        cursor.getString(idxInviteId),
                        cursor.getString(idxChatId),
                        cursor.getString(idxSender),
                        cursor.getString(idxReceiver),
                        cursor.getString(idxNick),
                        cursor.getString(idxTitle),
                        cursor.getString(idxType)
                );
                invitesList.add(invite);
            }
        }

        db.close();

        return invitesList;
    }
}
