package com.sitebridge.authentication.dto;

import java.util.Set;
import java.util.UUID;

public record AuthenticationResponse(
        String accessToken,
        String tokenType,
        long expiresIn,
        UUID userId,
        UUID organizationId,
        String firstName,
        String lastName,
        String email,
        Set<String> roles
) {
}