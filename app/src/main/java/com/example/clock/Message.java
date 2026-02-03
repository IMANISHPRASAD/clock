package com.example.clock;

public class Message {
    public String sender;
    public String text;
    public boolean seen;   // 👀 seen status

    public Message() { }

    public Message(String sender, String text) {
        this.sender = sender;
        this.text = text;
        this.seen = false; // default false
    }
}
