package com.example.helpchat.controller;

import com.example.helpchat.model.Room;
import com.example.helpchat.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // CREATE ROOM
    @PostMapping("/rooms")
    public Room createRoom(@RequestBody Map<String, Integer> request) {
        int expiryMinutes = request.getOrDefault("expiryMinutes", 30);
        return roomService.createRoom(expiryMinutes);
    }

    // GET ACTIVE ROOMS
    @GetMapping("/active")
    public List<Room> getActiveRooms() {
        return roomService.getActiveRooms();
    }
}
