package com.example.chat_backend.controller;

import com.example.chat_backend.dto.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("chat/{roomId}")
    //@SendTo("topic/{roomId}") no funciona para chatrooms
    public void chat(@DestinationVariable String roomId, ChatMessage message){
        messagingTemplate.convertAndSend("/topic/" + roomId, message);
        //return new ChatMessage(message.getUser(), message.getMessage());
    }
}
