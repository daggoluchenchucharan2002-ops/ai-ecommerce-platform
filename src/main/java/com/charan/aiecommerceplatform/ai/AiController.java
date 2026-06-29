package com.charan.aiecommerceplatform.ai;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/test")
    public String test() {
        return "AI Module Working Successfully!";
    }

    @GetMapping("/recommend")
    public String recommendProduct(
            @RequestParam(defaultValue = "Laptop for Java Developer") String keyword) {

        return aiService.recommendProduct(keyword);
    }
}