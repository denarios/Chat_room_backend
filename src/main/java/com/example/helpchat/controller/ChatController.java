
package com.example.helpchat.controller;

import com.example.helpchat.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

 @MessageMapping("/chat.send")
 @SendTo("/topic/team")
 public ChatMessage send(ChatMessage msg) {
   return msg;
 }
}
