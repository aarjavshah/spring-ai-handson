# spring-ai-handson

This is a sample project where I experiment with generative AI model's integration with java spring boot application

## Running with Gemini

Uses Spring Boot 4.2.1 and Spring AI 2.1.1. Requires Java 25, Maven 3.6.3
or newer, and PostgreSQL with pgvector. Set `JAVA_HOME` to your JDK 25
installation and ensure `mvn -version` reports Java 25.

On macOS with Homebrew's `openjdk@25`, select it with:

```bash
export JAVA_HOME="$(brew --prefix openjdk@25)/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

1. Start the database: `docker compose -f docker/docker-compose.yml up -d`.
2. Set `GEMINI_API_KEY` in your environment using a key from [Google AI Studio](https://aistudio.google.com/apikey). Do not put keys in source files.
3. Run `mvn spring-boot:run`.

Chat uses `gemini-2.5-flash`; override it with `GEMINI_CHAT_MODEL` if needed.
Embeddings use `gemini-embedding-001` with 768 dimensions and a new
`vector_store_gemini` table. Existing Mistral vectors remain untouched and cannot
be reused with Gemini. The car data loader populates the new table at startup,
which requires embedding API access and quota.
