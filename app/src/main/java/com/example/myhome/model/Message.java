package com.example.myhome.model;

public class Message {
    private String content;
    private String time;
    private boolean isSent;

    public Message(String content, String time, boolean isSent) {
        this.content = content;
        this.time = time;
        this.isSent = isSent;
    }

    public String getContent() { return content; }
    public String getTime() { return time; }
    public boolean isSent() { return isSent; }
}
