package com.talha.aihiring.demo;

import java.util.UUID;

public record DemoFlowRequest(
        UUID resumeId,
        UUID jobRoleId,
        UUID userId
) {
}
