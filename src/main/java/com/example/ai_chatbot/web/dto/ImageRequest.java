package com.example.ai_chatbot.web.dto;

public record ImageRequest(
    String prompt,
    String model // optional; if null, a sensible default will be used
) {}
