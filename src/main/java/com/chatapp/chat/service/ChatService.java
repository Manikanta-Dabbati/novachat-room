package com.chatapp.chat.service;

import com.chatapp.chat.model.*;
import com.chatapp.chat.repository.MessageRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final MessageRepository repo;

    public ChatService(MessageRepository repo) {
        this.repo = repo;
    }

    public Message saveMessage(Message message) {
        message.setTimestamp(LocalDateTime.now());
        message.setStatus(MessageStatus.SENT);
        return repo.save(message);
    }

    public List<Message> getConversation(String conversationId) {
        return repo.findByConversationIdOrderByTimestampAsc(conversationId);
    }

    public void markRead(Long id) {
        Message m = repo.findById(id).orElse(null);
        if (m != null) {
            m.setStatus(MessageStatus.READ);
            repo.save(m);
        }
    }
}