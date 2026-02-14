package com.talha.aihiring.dto.interview;

import java.util.List;

public record DecisionResult(
        String decision,
        String confidence,
        Double overallScore,
        List<String> reasons
) {
}
