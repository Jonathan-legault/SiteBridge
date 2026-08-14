package com.sitebridge.organization.dto;

import java.time.Instant;
import java.util.UUID;

public record OrganizationResponse(
        UUID id,
        String name,
        String slug,
        String code,
        Instant createdAt,
        Instant updatedAt
) {
}
