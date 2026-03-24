package com.group.chat.entity;

import java.io.Serializable;

public class ChatMessage implements Serializable {

    private String sender;
    private String content;

    // Default constructor (required for WebSocket)
    public ChatMessage() {
    }

    // Parameterized constructor
    public ChatMessage(String sender, String content) {
        this.sender = sender;
        this.content = content;
    }

    // Getter for sender
    public String getSender() {
        return sender;
    }

    // Setter for sender
    public void setSender(String sender) {
        this.sender = sender;
    }

    // Getter for content
    public String getContent() {
        return content;
    }

    // Setter for content
    public void setContent(String content) {
        this.content = content;
    }
}