package com.alpha.diamond_shop.dto;

import java.time.Instant;

public record HealthResponse(
        String status,
        String version,
        Instant timestamp
) {
}
