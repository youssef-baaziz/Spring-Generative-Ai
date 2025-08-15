package com.example.ai_chatbot.service;

import com.example.ai_chatbot.domain.ChatMessage;
import com.example.ai_chatbot.repo.ChatMessageRepository;
import com.example.ai_chatbot.openrouter.OpenRouterClient;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ChatService {
    private final ChatMessageRepository repo;
    private final OpenRouterClient openrouter;

    public ChatService(ChatMessageRepository repo, OpenRouterClient openrouter) {
        this.repo = repo;
        this.openrouter = openrouter;
    }

    public String askOpenAi(String message) {
        // call OpenRouter directly
        String model = "meta-llama/llama-3.1-70b-instruct";
        String reply = openrouter.chat(model, message);

        save("openrouter", model, message, ChatMessage.Role.USER);
        save("openrouter", model, reply, ChatMessage.Role.ASSISTANT);
        return reply;
    }

    private void save(String provider, String model, String content, ChatMessage.Role role) {
        repo.save(ChatMessage.builder()
            .provider(provider)
            .model(model)
            .role(role)
            .content(content)
            .createdAt(Instant.now())
            .build());
    }
}
