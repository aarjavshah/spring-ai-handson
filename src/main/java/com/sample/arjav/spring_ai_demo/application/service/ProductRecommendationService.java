package com.sample.arjav.spring_ai_demo.application.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ProductRecommendationService {

  private final ChatModel chatModel;

  public ProductRecommendationService(ChatModel chatModel) {
    this.chatModel = chatModel;
  }

  public String generateRecommendations(String searchString) {

    return chatModel.call(new Prompt(searchString)).toString();
  }
}

