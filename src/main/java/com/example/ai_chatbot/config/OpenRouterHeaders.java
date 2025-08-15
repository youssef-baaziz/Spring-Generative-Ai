package com.example.ai_chatbot.config;

import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenRouterHeaders {
    @Bean
    public RestClientCustomizer openRouterHeadersCustomizer() {
        return builder -> builder
            .defaultHeader("HTTP-Referer", "http://localhost:4200") // your app URL
            .defaultHeader("X-Title", "AI Chatbot (Spring)");
    }
}
