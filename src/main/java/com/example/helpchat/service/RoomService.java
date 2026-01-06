package com.example.helpchat.service;

import com.example.helpchat.model.Room;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final Map<String, Room> rooms = new ConcurrentHashMap<>();

    // roomId -> active users
    private final Map<String, Set<String>> activeUsers = new ConcurrentHashMap<>();

    public Room createRoom(int expiryMinutes) {
        String roomId = UUID.randomUUID().toString().substring(0, 8);
        Instant expiresAt = Instant.now().plus(expiryMinutes, ChronoUnit.MINUTES);

        Room room = new Room(roomId, expiresAt, 5);
        rooms.put(roomId, room);
        activeUsers.put(roomId, ConcurrentHashMap.newKeySet());

        return room;
    }

    public boolean roomExists(String roomId) {
        return rooms.containsKey(roomId);
    }

    public boolean isRoomExpired(String roomId) {
        Room room = rooms.get(roomId);
        return room.getExpiresAt().isBefore(Instant.now());
    }

    public boolean joinRoom(String roomId, String userId) {
        Set<String> users = activeUsers.get(roomId);

        if (users.size() >= 5) {
            return false; // room full
        }

        users.add(userId);
        return true;
    }

    public void leaveRoom(String roomId, String userId) {
        Set<String> users = activeUsers.get(roomId);
        if (users != null) {
            users.remove(userId);
        }
    }

    public List<Room> getActiveRooms() {
        Instant now = Instant.now();
        return rooms.values()
                .stream()
                .filter(room -> room.getExpiresAt().isAfter(now))
                .collect(Collectors.toList());
    }
}
