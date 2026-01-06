package com.example.helpchat.controller;

import com.example.helpchat.model.ChatMessage;
import com.example.helpchat.model.JoinRoomRequest;
import com.example.helpchat.service.RoomService;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final RoomService roomService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(RoomService roomService,
                          SimpMessagingTemplate messagingTemplate) {
        this.roomService = roomService;
        this.messagingTemplate = messagingTemplate;
    }

    // JOIN ROOM (AUTH + LIMIT)
    @MessageMapping("/room.join")
    public void joinRoom(JoinRoomRequest request) {

        String roomId = request.getRoomId();
        String userId = request.getUserId();

        if (!roomService.roomExists(roomId)) {
            throw new RuntimeException("Room not found");
        }

        if (roomService.isRoomExpired(roomId)) {
            throw new RuntimeException("Room expired");
        }

        boolean joined = roomService.joinRoom(roomId, userId);
        if (!joined) {
            throw new RuntimeException("Room is full");
        }

        // notify room
        messagingTemplate.convertAndSend(
                "/topic/room/" + roomId,
                userId + " joined the room"
        );
    }

    // SEND MESSAGE
    @MessageMapping("/chat.send/{roomId}")
    public void sendMessage(@DestinationVariable String roomId,
                            ChatMessage message) {

        messagingTemplate.convertAndSend(
                "/topic/room/" + roomId,
                message
        );
    }
}
