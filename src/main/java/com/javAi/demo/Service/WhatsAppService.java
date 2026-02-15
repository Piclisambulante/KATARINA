package com.javAi.demo.Service;

import com.javAi.demo.repository.MessageRepository;

import org.springframework.stereotype.Service;

import com.javAi.demo.models.Direction;
import com.javAi.demo.models.Message;

@Service
public class WhatsAppService {

    private final ConversationService conversationService;
    private final MessageRepository messageRepository;

    public WhatsAppService(ConversationService conversationService, MessageRepository messageRepository) {
        this.conversationService = conversationService;
        this.messageRepository = messageRepository;

    }

    public void handleIncomingMessage(String phoneNumber, String messageContent) {
        Message message = new Message();
        message.setPhoneNumber(phoneNumber);
        message.setContent(messageContent);
        message.setDirection(Direction.USER);

        messageRepository.save(message);    
        
    }   
}