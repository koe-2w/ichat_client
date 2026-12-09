package com.example.myapplication.app;

import java.util.List;
import java.util.Map;

public class Models {
    enum AuthCode{
        SIGN_UP,
        SIGN_IN
    }

    public enum AuthStatus {
        SUCCESS,
        FAIL
    }

    public static class AuthPack {
        String user_id;
        String nick;
        String key;
        Integer auth_code;
        public AuthPack(String user_id, String nick, String key, Integer auth_code) {
            this.user_id = user_id;
            this.nick = nick;
            this.key = key;
            this.auth_code = auth_code;
        }

        public AuthPack(String user_id, String key, Integer auth_code) {
            this(user_id, "", key, auth_code);
        }
    }

    class Message {
        String message_id;
        String chat_id;
        String user_id;
        String nick;
        String message;
        String time;
        String type;

        public Message(String message_id, String chat_id, String title, String user_id, String nick, String message, String time, String type) {
            this.message_id = message_id;
            this.chat_id = chat_id;
            this.user_id = user_id;
            this.nick = nick;
            this.message = message;
            this.time = time;
            this.type = type;
        }
    }

    class Chat {
        public Chat(String chat_id, String title, String type, List<String> owners, Map<String, String> members, List<Message> messages) {

        }
    }

}
