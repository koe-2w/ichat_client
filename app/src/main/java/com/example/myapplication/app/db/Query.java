package com.example.myapplication.app.db;

public class Query {
    public static String script = """
    CREATE TABLE IF NOT EXISTS chats (
        chat_id varchar(255) primary key,
        title varchar(255),
        type varchar(255)
    );
    
    CREATE TABLE IF NOT EXISTS user_chats (
        chat_id varchar(255) references chats(chat_id) on delete cascade,
        user_id varchar(255),
        nick varchar(255),
        owner integer
    );
    CREATE TABLE IF NOT EXISTS messages (
        message_id varchar(255) primary key,
        chat_id varchar(255) references chats(chat_id) on delete cascade,
        user_id varchar(255) references user_chats(user_id),
        message text,
        time text,
        type varchar(255)
    );
    
    CREATE TABLE IF NOT EXISTS invites (
        invite_id varchar(255) primary key,
        chat_id varchar(255),
        sender varchar(255),
        receiver varchar(255),
        nick varchar(255),
        title varchar(255),
        type varchar(255)
    );
    """;

    public static String createProfiles = """
        CREATE TABLE IF NOT EXISTS profiles (
            user_id varchar(20) primary key,
            nick varchar(20),
            key varchar(20),
            active int
        )   
    """;

    public static String delete_message_db = "drop table if exists messages";

    public static String clean_invites = "delete from invites";
    public static String clean_chats = "delete from chats";
    public static String clean_messages = "delete from messages";
    public static String clean_user_chats = "delete from user_chats";

    public static String delete_profile = "delete from profiles where user_id = ?";
    public static String add_profile = "insert into profiles(user_id, nick, key) values(?, ?, ?)";
    public static String update_active = "update profiles set active = ? where user_id = ?";
    public static String add_chat = "insert into chats(chat_id, title, type) values(?, ?, ?)";
    public static String add_message = "insert into messages(message_id, chat_id, user_id, time, type) values(?, ?, ?, ?, ?)";
    public static String add_invite = "insert into invites(invite_id, chat_id, sender, receiver, title, type) values(?, ?, ?, ?)";
    public static String get_nick = "select nick from user_chats where user_id = ?";
    public static String get_messages = """
            SELECT
                m.message_id,
                m.chat_id,
                m.user_id,
                uc.nick,
                m.message,
                m.time,
                m.type
            FROM messages m
            LEFT JOIN user_chats uc
                ON m.user_id = uc.user_id AND m.chat_id = uc.chat_id
            WHERE m.chat_id = ?
            """;
    public static String get_invites = "select * from invites";
    public static String get_chats = """
            WITH LastMessages AS (
              SELECT
                  chat_id,
                  message,
                  time,
                  ROW_NUMBER() OVER (PARTITION BY chat_id ORDER BY time DESC, rowid DESC) AS rn
              FROM messages
          )
          SELECT
              c.chat_id,
              c.title,
              c.type,
              lm.message,
              lm.time
          FROM chats c
          INNER JOIN user_chats uc ON c.chat_id = uc.chat_id
          LEFT JOIN LastMessages lm ON c.chat_id = lm.chat_id AND lm.rn = 1
          WHERE uc.user_id = ?
          ORDER BY lm.time DESC, c.rowid DESC;
            """;
    public static String get_profiles = "select user_id, nick, key, active from profiles";


}
