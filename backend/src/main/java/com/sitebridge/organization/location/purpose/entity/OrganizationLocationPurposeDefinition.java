package com.sitebridge.organization.location.purpose.entity;

import com.sitebridge.organization.location.purpose.OrganizationLocationPurposeCode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "organization_location_purpose_definitions")
public class OrganizationLocationPurposeDefinition {

    @Id
    @Enumerated(EnumType.STRING)
    @Column(name = "code", nullable = false, length = 50)
    private OrganizationLocationPurposeCode code;

    @Column(name = "description", nullable = false, length = 150)
    private String description;

    protected OrganizationLocationPurposeDefinition() {
    }

    public OrganizationLocationPurposeCode getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}