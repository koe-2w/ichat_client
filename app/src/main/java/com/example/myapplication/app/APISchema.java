package com.example.myapplication.app;

public class APISchema {
    public static String signIn = "/users/sign-in"; // POST
    public static String signUp = "/users/sign-up"; // POST
    public static String findUser = "/users/find"; // GET


    public static String syncUpdate = "/chats/sync_update"; // POST
    public static String delChat = "/chats/del_chat"; // POST
    public static String groupInvite = "/chats/group_invite"; // POST
    public static String directInvite = "/chats/direct_invite"; // POST
    public static String directJoin = "/chats/direct_join"; // POST
    public static String groupJoin = "/chats/group_join"; // POST
    public static String cancelInvite = "/chats/cancel_invite"; // POST
    public static String rejectInvite = "/chats/reject_invite"; // POST
    public static String leave = "/chats/leave"; // POST
    public static String new_group = "/chats/new_group"; // POST

    public static String uploadFile = "/files/upload"; // POST
    public static String downloadFile = "/files/%s"; // GET


}
