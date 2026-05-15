package com.upf.readersblog.controller;

import com.upf.readersblog.dto.recommendation.RecommendationResponse;
import com.upf.readersblog.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping
    public RecommendationResponse generate() {
        return recommendationService.generateRecommendations();
    }
}
