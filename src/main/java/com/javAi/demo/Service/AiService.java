package com.javAi.demo.Service;

import com.javAi.demo.DTO.IaDecisionDTO;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final OpenAiChatModel model;

    public AiService(OpenAiChatModel model) {
        this.model = model;
    }

    public IaDecisionDTO analyzeConversation(String conversation) {

        String prompt = """
        Analise a conversa e responda em JSON:
        {
          "intent": "SUPORTE | VENDAS | OUTRO",
          "summary": "resumo curto",
          "escalateToHuman": true|false
        }

        Conversa:
        %s
        """.formatted(conversation);

        String response = model.generate(prompt);

        IaDecisionDTO dto = new IaDecisionDTO();

        dto.setSummary(response);
        dto.setIntent("SUPORTE");
        dto.setEscalateToHuman(response.toLowerCase().contains("humano"));

        return dto;
    }
}
