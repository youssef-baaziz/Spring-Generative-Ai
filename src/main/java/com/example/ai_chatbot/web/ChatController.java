package com.example.ai_chatbot.web;

import com.example.ai_chatbot.service.ChatService;
import com.example.ai_chatbot.web.dto.ChatRequest;
import com.example.ai_chatbot.web.dto.ChatResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin // si tu testes depuis un front séparé
public class ChatController {

    private final ChatService service;

    @PostMapping("/openai")
    @Operation(summary = "Chat avec OpenRouter/OpenAI")
    public ChatResponse openai(@RequestBody ChatRequest req) {
        return new ChatResponse(service.askOpenAi(req.message()));
    }

    // @PostMapping("/ollama")
    // @Operation(summary = "Chat avec Ollama (llama3.2)")
    // public ChatResponse ollama(@RequestBody ChatRequest req) {
    //     return new ChatResponse(service.askOllama(req.message()));
    // }
}
