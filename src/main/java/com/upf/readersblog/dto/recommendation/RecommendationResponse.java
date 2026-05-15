package com.upf.readersblog.dto.recommendation;

import java.util.List;

public record RecommendationResponse(
        String recommendationText,
        List<String> suggestedTitles
) {
}
