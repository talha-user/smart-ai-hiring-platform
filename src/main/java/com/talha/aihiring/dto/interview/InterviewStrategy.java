package com.talha.aihiring.dto.interview;

import java.util.List;

public record InterviewStrategy (
        String type,
        List<String> skillsToFocus
){
}
