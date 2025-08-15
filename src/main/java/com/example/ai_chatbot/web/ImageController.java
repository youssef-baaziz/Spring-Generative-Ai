// src/main/java/com/example/ai_chatbot/web/ImageController.java
package com.example.ai_chatbot.web;

import com.example.ai_chatbot.openrouter.OpenRouterClient;
import com.example.ai_chatbot.web.dto.ImageRequest;
import com.example.ai_chatbot.web.dto.ImageResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/image")
@RequiredArgsConstructor
@CrossOrigin
public class ImageController {

    private final OpenRouterClient client;

    @PostMapping("/generate")
    @Operation(summary = "Generate an image via OpenRouter and return the image URL")
    public ImageResponse generate(@RequestBody ImageRequest req) {
        String model = (req.model() == null || req.model().isBlank())
                ? "stability-ai/stable-diffusion-xl"  // default image model
                : req.model();

        String url = client.generateImage(model, req.prompt());
        return new ImageResponse(url);
    }
}
