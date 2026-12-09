package com.example.myapplication;

import android.net.Uri;

public class Models {

    public static class Profile {
        public String user_id;
        public String nick;
        public String key;
        public int active;

        public Profile(String user_id, String nick, String key, int active) {
            this.user_id = user_id;
            this.nick = nick;
            this.key = key;
            this.active = active;
        }
    }

    public static class Chat {
        public String chat_id;
        public String title;
        public String message;

        public Chat(String chat_id, String title, String message) {
            this.chat_id = chat_id;
            this.title = title;
            this.message = message;
        }
    }
    public static class User {
        public String user_id;
        public String nick;

        public User(String user_id, String nick) {
            this.user_id = user_id;
            this.nick = nick;
        }
    }

    public static class Invite {
        public String inviteId;
        public String chatId;
        public String sender;
        public String receiver;
        public String nick;
        public String title;
        public String type;

        public Invite(String inviteId, String chatId, String sender, String receiver, String nick, String title, String type) {
            this.inviteId = inviteId;
            this.chatId = chatId;
            this.sender = sender;
            this.receiver = receiver;
            this.nick = nick;
            this.title = title;
            this.type = type;
        }
    }

    public static class Message {
        public String content;
        public String time;
        public String nick;
        public String user_id;
        public String type;


        public Message(String user_id, String nick, String content, String time, String type) {
            this.user_id = user_id;
            this.nick = nick;
            this.content = content;
            this.time = time;
            this.type = type;
        }


        public boolean isImage() {
            return !this.type.equals("text");
        }
    }

}
