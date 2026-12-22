package com.sample.arjav.spring_ai_demo;

import com.sample.arjav.spring_ai_demo.application.service.ProductRecommendationService;
import com.sample.arjav.spring_ai_demo.rag.config.AiConfig;
import com.sample.arjav.spring_ai_demo.rag.service.AIAssistantService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.text.GoogleGenAiTextEmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.autoconfigure.PgVectorStoreAutoConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    classes = {AiConfig.class, ProductRecommendationService.class, AIAssistantService.class},
    properties = "GEMINI_API_KEY=test-key")
@EnableAutoConfiguration(exclude = {
    DataSourceAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class,
    DataJpaRepositoriesAutoConfiguration.class,
    PgVectorStoreAutoConfiguration.class
})
class SpringAiDemoApplicationTests {

  @MockitoBean private VectorStore vectorStore;

  @Autowired private ChatModel chatModel;
  @Autowired private EmbeddingModel embeddingModel;
  @Autowired private Environment environment;

  @Test
  void contextLoadsWithGeminiChatAndMatchingEmbeddingDimensions() {
    assertThat(chatModel).isInstanceOf(GoogleGenAiChatModel.class);
    assertThat(chatModel.getDefaultOptions().getModel())
        .isEqualTo(environment.getRequiredProperty("spring.ai.google.genai.chat.model"));
    assertThat(embeddingModel).isInstanceOf(GoogleGenAiTextEmbeddingModel.class);
    var geminiEmbeddingModel = (GoogleGenAiTextEmbeddingModel) embeddingModel;
    assertThat(geminiEmbeddingModel.options.getDimensions())
        .isEqualTo(environment.getRequiredProperty(
            "spring.ai.vectorstore.pgvector.dimensions", Integer.class));
  }
}
