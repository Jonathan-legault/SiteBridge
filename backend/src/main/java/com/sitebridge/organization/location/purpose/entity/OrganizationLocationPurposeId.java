package com.sitebridge.organization.location.purpose.entity;

import com.sitebridge.organization.location.purpose.OrganizationLocationPurposeCode;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class OrganizationLocationPurposeId implements Serializable {

    @Column(name = "organization_location_id", nullable = false)
    private UUID organizationLocationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "purpose_code", nullable = false, length = 50)
    private OrganizationLocationPurposeCode purposeCode;

    protected OrganizationLocationPurposeId() {
    }

    public OrganizationLocationPurposeId(
            UUID organizationLocationId,
            OrganizationLocationPurposeCode purposeCode
    ) {
        this.organizationLocationId = organizationLocationId;
        this.purposeCode = purposeCode;
    }

    public UUID getOrganizationLocationId() {
        return organizationLocationId;
    }

    public OrganizationLocationPurposeCode getPurposeCode() {
        return purposeCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrganizationLocationPurposeId that)) return false;

        return Objects.equals(
                organizationLocationId,
                that.organizationLocationId
        ) && purposeCode == that.purposeCode;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                organizationLocationId,
                purposeCode
        );
    }
}