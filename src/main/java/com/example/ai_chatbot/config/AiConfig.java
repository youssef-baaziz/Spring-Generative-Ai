package com.example.ai_chatbot.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Primary;

@Configuration
public class AiConfig {
    @Bean
    @Primary
    public ChatClient openAiClient(OpenAiChatModel model) {
        return ChatClient.builder(model).build();
    }
}