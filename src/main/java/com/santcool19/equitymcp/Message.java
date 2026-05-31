package com.santcool19.equitymcp;

import jakarta.persistence.*;

@Entity
@Table(name = "mcp_messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String sender;
    private String recipient; // e.g., investment-analyzer or chat-client
    @Lob
    private String payload;
    private boolean delivered = false;

    public Message() {}

    public Message(String sender, String recipient, String payload) {
        this.sender = sender;
        this.recipient = recipient;
        this.payload = payload;
    }

    public Long getId() { return id; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
    public boolean isDelivered() { return delivered; }
    public void setDelivered(boolean delivered) { this.delivered = delivered; }
}

