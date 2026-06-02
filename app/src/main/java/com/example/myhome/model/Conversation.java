package com.example.myhome.model;

public class Conversation {
    private String name;
    private String lastMessage;
    private String time;
    private int avatarRes;
    private boolean isPinned;

    public Conversation(String name, String lastMessage, String time, int avatarRes, boolean isPinned) {
        this.name = name;
        this.lastMessage = lastMessage;
        this.time = time;
        this.avatarRes = avatarRes;
        this.isPinned = isPinned;
    }

    public String getName() { return name; }
    public String getLastMessage() { return lastMessage; }
    public String getTime() { return time; }
    public int getAvatarRes() { return avatarRes; }
    public boolean isPinned() { return isPinned; }
}
