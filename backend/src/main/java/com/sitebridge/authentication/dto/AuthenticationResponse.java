package com.sitebridge.authentication.dto;

import java.util.Set;
import java.util.UUID;

public record AuthenticationResponse(
        String accessToken,
        String tokenType,
        UUID userId,
        UUID organisationId,
        String firstName,
        String lastName,
        String email,
        Set<String> roles
) {
}
