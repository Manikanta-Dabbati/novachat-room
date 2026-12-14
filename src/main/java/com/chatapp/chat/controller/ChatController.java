package com.chatapp.chat.controller;

import com.chatapp.chat.model.*;
import com.chatapp.chat.service.*;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class ChatController {

    private final SimpMessagingTemplate template;
    private final ChatService chatService;

    public ChatController(SimpMessagingTemplate template, ChatService chatService) {
        this.template = template;
        this.chatService = chatService;
    }

    @GetMapping("/")
    public String home() {
        return "chat";
    }

    @GetMapping("/history/{conversationId}")
    @ResponseBody
    public List<Message> history(@PathVariable String conversationId) {
        return chatService.getConversation(conversationId);
    }

    @MessageMapping("/send")
public void send(Message message) {

    String convId = generateConversationId(
            message.getSender(),
            message.getReceiver()
    );

    message.setConversationId(convId);

    Message saved = chatService.saveMessage(message);

    // Send to receiver
    template.convertAndSendToUser(
            message.getReceiver(),
            "/queue/messages",
            saved
    );

    // ALSO send back to sender
    template.convertAndSendToUser(
            message.getSender(),
            "/queue/messages",
            saved
    );
}

    private String generateConversationId(String u1, String u2) {
        return (u1.compareTo(u2) < 0) ? u1 + "_" + u2 : u2 + "_" + u1;
    }
}