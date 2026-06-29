package com.charan.aiecommerceplatform.ai;

import com.charan.aiecommerceplatform.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class RecommendationEngine {

    public int calculateScore(String keyword, Product product, double budget) {

        String name = product.getName() == null ? "" : product.getName().toLowerCase();
        String description = product.getDescription() == null ? "" : product.getDescription().toLowerCase();
        String category = product.getCategory() == null ? "" : product.getCategory().toLowerCase();
        double price = product.getPrice();

        int score = 0;

        if ((keyword.contains("mobile") || keyword.contains("phone") || keyword.contains("smartphone"))
                && (name.contains("iphone") || category.contains("mobile") || description.contains("smartphone"))) {
            score += 5;
        }

        if (keyword.contains("laptop")
                && (name.contains("laptop") || category.contains("laptop") || description.contains("laptop"))) {
            score += 5;
        }

        if (keyword.contains("apple")
                && (name.contains("iphone") || description.contains("apple"))) {
            score += 3;
        }

        if (keyword.contains("iphone") && name.contains("iphone")) {
            score += 4;
        }

        if ((keyword.contains("student") || keyword.contains("developer") || keyword.contains("coding"))
                && (name.contains("laptop") || description.contains("laptop") || category.contains("laptop"))) {
            score += 3;
        }

        if (keyword.contains("gaming")
                && (name.contains("gaming") || description.contains("gaming"))) {
            score += 3;
        }

        if (keyword.contains("premium")
                && (description.contains("flagship") || name.contains("iphone"))) {
            score += 2;
        }

        if ((keyword.contains("cheap") || keyword.contains("budget") || keyword.contains("low price"))
                && price <= 50000) {
            score += 2;
        }

        if (budget > 0 && price <= budget) {
            score += 2;
        }

        if (budget > 0 && price > budget) {
            score -= 5;
        }

        return score;
    }
}