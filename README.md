# AI Chatbot with Image Generation

This Spring Boot application provides a simple AI-powered chatbot with optional image generation.
It integrates with OpenRouter/OpenAI-compatible APIs to handle natural language conversations and, when supported, generate images from text prompts.

**Features**

* Conversational AI endpoint (`/api/chat/openai`)
* Image generation endpoint (`/api/image/generate`)
* RESTful API with Swagger UI documentation
* Easily configurable API keys via `application.yml`

**Technologies**

* Java 17+
* Spring Boot
* Spring AI
* Maven

**Usage**

1. Configure API keys in `application.yml`
2. Run the application
3. Access Swagger UI at `/swagger-ui/index.html`

