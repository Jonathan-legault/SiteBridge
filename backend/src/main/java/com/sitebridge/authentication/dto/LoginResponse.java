package com.sitebridge.authentication.dto;

import java.util.List;
import java.util.UUID;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn,
        UUID userId,
        UUID organizationId,
        String email,
        List<String> roles
) {
}
