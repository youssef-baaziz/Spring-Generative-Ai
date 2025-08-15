# AI Chatbot with Image Generation

This Spring Boot application provides a simple AI-powered chatbot with optional image generation.
It integrates with OpenRouter/OpenAI-compatible APIs to handle natural language conversations and, when supported, generate images from text prompts.

**Features**

* Conversational AI endpoint (`/api/chat/openai`)
* Image generation endpoint (`/api/image/generate`)
* RESTful API with Swagger UI documentation
* Environment-based configuration for API keys

**Technologies**

* Java 17+
* Spring Boot
* Spring AI
* Maven

**Setup**

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd Spring-Generative-Ai-main
   ```

2. **Set up environment variables**
   
   Copy `env.example` to `.env` and fill in your API keys:
   ```bash
   cp env.example .env
   ```
   
   Required variables:
   - `OPENAI_API_KEY`: Your OpenAI API key
   - `OPENROUTER_API_KEY`: Your OpenRouter API key
   
   Optional variables:
   - `OLLAMA_BASE_URL`: Ollama server URL (default: http://localhost:11434/)
   - `OLLAMA_MODEL`: Ollama model name (default: llama3.2)

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the application**
   - Swagger UI: http://localhost:8081/swagger-ui.html
   - API Docs: http://localhost:8081/v3/api-docs
   - H2 Console: http://localhost:8081/h2-console

**Security Note**
Never commit API keys to version control. Use environment variables or `.env` files (which should be in `.gitignore`).

