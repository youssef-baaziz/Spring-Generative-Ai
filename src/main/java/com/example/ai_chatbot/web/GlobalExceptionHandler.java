package com.example.ai_chatbot.web;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.ResourceAccessException;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(RestClientResponseException.class)
  public ResponseEntity<?> handleRest(RestClientResponseException ex) {
    return ResponseEntity.status(ex.getRawStatusCode())
        .body(Map.of(
          "provider", "openrouter",
          "status", ex.getRawStatusCode(),
          "reason", ex.getStatusText(),
          "body", ex.getResponseBodyAsString()
        ));
  }

  @ExceptionHandler(ResourceAccessException.class)
  public ResponseEntity<?> handleConn(ResourceAccessException ex) {
    return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
        .body(Map.of(
          "error", "Cannot reach provider",
          "detail", ex.getMessage()
        ));
  }
}
