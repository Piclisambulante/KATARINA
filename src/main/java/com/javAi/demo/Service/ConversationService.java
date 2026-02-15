package com.javAi.demo.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.javAi.demo.models.Message;
import com.javAi.demo.repository.MessageRepository;
import com.javAi.demo.DTO.IaDecisionDTO;

@Service
public class ConversationService {

    private final MessageRepository repository;
    private final AiService aiService;

    public ConversationService(MessageRepository repository, AiService aiService) {
        this.repository = repository;
        this.aiService = aiService;
    }

    public IaDecisionDTO process(String phoneNumber) {

        List<Message> history =
            repository.findTop10ByPhoneNumberOrderByCreatedAtDesc(phoneNumber);

        String conversation = history.stream()
            .map(m -> m.getDirection() + ": " + m.getContent())
            .collect(Collectors.joining("\n"));

        return aiService.analyzeConversation(conversation);
    }
}
