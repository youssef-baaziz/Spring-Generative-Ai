package com.example.ai_chatbot.openrouter;

import org.springframework.web.client.RestClientResponseException;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.IOException;
import java.util.List;
import java.util.Map;

@Component
public class OpenRouterClient {

    private final RestClient http;
    private final ObjectMapper om = new ObjectMapper();

    public OpenRouterClient(
        @Value("${openrouter.api-key:${OPENROUTER_API_KEY:}}") String apiKey
    ) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                "Missing OpenRouter API key. Set openrouter.api-key in application.yml " +
                "or the OPENROUTER_API_KEY environment variable.");
        }
        this.http = RestClient.builder()
            .baseUrl("https://openrouter.ai/api/v1")
            .defaultHeader("Authorization", "Bearer " + apiKey)
            .defaultHeader("Content-Type", "application/json")
            .defaultHeader("HTTP-Referer", "http://localhost:4200")
            .defaultHeader("X-Title", "AI Chatbot (Spring)")
            .build();
    }

    /** Calls OpenRouter (OpenAI-compatible) /chat/completions */
    public String chat(String model, String userMessage) {
        Map<String, Object> body = Map.of(
            "model", model,
            "messages", List.of(Map.of("role", "user", "content", userMessage))
        );

        // Minimal response DTO-free extraction
        Map<?, ?> res = this.http.post()
                .uri("/chat/completions")
                .body(body)
                .retrieve()
                .body(Map.class);

        // Navigate JSON: choices[0].message.content
        List<?> choices = (List<?>) res.get("choices");
        if (choices == null || choices.isEmpty()) return "(no choices)";
        Map<?, ?> ch0 = (Map<?, ?>) choices.get(0);
        Map<?, ?> msg = (Map<?, ?>) ch0.get("message");
        return (msg != null && msg.get("content") != null) ? msg.get("content").toString() : "(no content)";
    }
    private JsonNode parseJson(String json) {
        try {
            return om.readTree(json);
        } catch (IOException e) {
            throw new IllegalStateException("Invalid JSON from provider: " + json, e);
        }
    }

    /** Try /responses first, then fallback to /images/generations. Returns first image URL. */
    public String generateImage(String model, String prompt) {
        try {
            // 🟢 1) If model is Flux or other /responses model
            if (model.equals("black-forest-labs/flux-dev") ||
                model.startsWith("stability-ai/") ||
                model.contains("sd") ||  // covers many Stable Diffusion models
                model.contains("flux")) {
    
                String json = this.http.post()
                        .uri("/responses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .body(Map.of(
                            "model", model,
                            "input", prompt
                        ))
                        .retrieve()
                        .body(String.class);
    
                JsonNode root = parseJson(json);
                JsonNode image = root.path("output").path(0).path("content").path(0).path("image");
                if (image.isTextual()) {
                    return image.asText();
                }
                throw new IllegalStateException("No image URL found in /responses payload: " + json);
            }
    
            // 🟢 2) Otherwise → try OpenAI-style /images/generations
            String json = this.http.post()
                    .uri("/images/generations")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                        "model", model,
                        "prompt", prompt,
                        "size", "1024x1024"
                    ))
                    .retrieve()
                    .body(String.class);
    
            JsonNode root = parseJson(json);
            JsonNode first = root.path("data").path(0);
            if (first.hasNonNull("url")) {
                return first.get("url").asText();
            }
            if (first.hasNonNull("b64_json")) {
                return "data:image/png;base64," + first.get("b64_json").asText();
            }
            throw new IllegalStateException("No image URL/base64 in /images/generations payload: " + json);
    
        } catch (RestClientResponseException e) {
            throw new IllegalStateException(
                "OpenRouter API error " + e.getRawStatusCode() + ": " + e.getResponseBodyAsString(), e);
        }
    }
}
