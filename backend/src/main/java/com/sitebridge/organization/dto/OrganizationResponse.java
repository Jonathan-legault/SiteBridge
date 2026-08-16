package com.sitebridge.organization.dto;

import com.sitebridge.organization.OrganizationStatus;

import java.time.Instant;
import java.util.UUID;

public record OrganizationResponse(
        UUID id,
        String name,
        String code,
        String mainPhone,
        String mainEmail,
        String website,
        OrganizationStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}