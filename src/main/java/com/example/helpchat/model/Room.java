package com.example.helpchat.model;

import java.time.Instant;

public class Room {

    private String roomId;
    private Instant expiresAt;
    private int maxUsers;

    public Room(String roomId, Instant expiresAt, int maxUsers) {
        this.roomId = roomId;
        this.expiresAt = expiresAt;
        this.maxUsers = maxUsers;
    }

    public String getRoomId() {
        return roomId;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public int getMaxUsers() {
        return maxUsers;
    }
}
