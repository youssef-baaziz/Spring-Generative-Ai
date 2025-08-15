package com.example.ai_chatbot.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ChatMessage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String provider; // "openai" | "ollama"
    private String model;    // "gpt-4o" | "llama3.2"
    @Enumerated(EnumType.STRING)
    private Role role;       // USER / ASSISTANT

    @Lob
    private String content;

    private Instant createdAt;

    public enum Role { USER, ASSISTANT }
}
