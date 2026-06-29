package com.charan.aiecommerceplatform.ai;

import com.charan.aiecommerceplatform.entity.Product;
import com.charan.aiecommerceplatform.repository.ProductRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiService {

    private final ChatClient chatClient;
    private final ProductRepository productRepository;
    private final RecommendationEngine recommendationEngine;

    public AiService(ChatClient.Builder chatClientBuilder,
                     ProductRepository productRepository,
                     RecommendationEngine recommendationEngine) {
        this.chatClient = chatClientBuilder.build();
        this.productRepository = productRepository;
        this.recommendationEngine = recommendationEngine;
    }

    public String recommendProduct(String userRequirement) {

        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            return "No products available in the database.";
        }

        StringBuilder productList = new StringBuilder();

        for (Product product : products) {
            productList.append("Product Name: ").append(product.getName())
                    .append(", Description: ").append(product.getDescription())
                    .append(", Price: ").append(product.getPrice())
                    .append("\n");
        }

        try {
            return chatClient.prompt()
                    .user("User requirement: " + userRequirement +
                            "\nAvailable products:\n" + productList +
                            "\nRecommend the best matching product from the available products only.")
                    .call()
                    .content();

        } catch (Exception e) {
            return getFallbackRecommendation(userRequirement, products);
        }
    }

    private String getFallbackRecommendation(String userRequirement, List<Product> products) {

        String keyword = userRequirement.toLowerCase();
        double budget = extractBudget(keyword);

        Product bestProduct = null;
        int bestScore = 0;

        for (Product product : products) {
            int score = recommendationEngine.calculateScore(keyword, product, budget);

            if (score > bestScore) {
                bestScore = score;
                bestProduct = product;
            }
        }

        if (bestProduct == null || bestScore == 0) {
            return "No suitable product found for: " + userRequirement;
        }

        return buildRecommendationResponse(userRequirement, bestProduct, bestScore);
    }

    private String buildRecommendationResponse(String userRequirement, Product product, int score) {

        StringBuilder response = new StringBuilder();

        response.append("AI service is currently unavailable.\n");
        response.append("Showing best smart recommendation from the database:\n\n");

        response.append("=== AI Recommendation ===\n\n");
        response.append("Based on your requirement: \"").append(userRequirement).append("\", I recommend:\n\n");
        response.append("Product: ").append(product.getName()).append("\n");
        response.append("Description: ").append(product.getDescription()).append("\n");
        response.append("Price: ₹").append(product.getPrice()).append("\n");
        response.append("Match Score: ").append(score).append("\n");
        response.append("Reason: This product has the highest match score based on your requirement.\n");

        return response.toString();
    }

    private double extractBudget(String keyword) {

        String numbersOnly = keyword.replaceAll("[^0-9]", " ").trim();

        if (numbersOnly.isEmpty()) {
            return 0;
        }

        String[] parts = numbersOnly.split("\\s+");

        try {
            return Double.parseDouble(parts[0]);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}