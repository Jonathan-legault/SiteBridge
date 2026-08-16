package com.sitebridge.organization.location.purpose.entity;

import com.sitebridge.organization.location.entity.OrganizationLocation;
import jakarta.persistence.*;

@Entity
@Table(name = "organization_location_purposes")
public class OrganizationLocationPurpose {

    @EmbeddedId
    private OrganizationLocationPurposeId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("organizationLocationId")
    @JoinColumn(
            name = "organization_location_id",
            nullable = false
    )
    private OrganizationLocation organizationLocation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("purposeCode")
    @JoinColumn(
            name = "purpose_code",
            nullable = false
    )
    private OrganizationLocationPurposeDefinition purposeDefinition;

    protected OrganizationLocationPurpose() {
    }

    public OrganizationLocationPurpose(
            OrganizationLocation organizationLocation,
            OrganizationLocationPurposeDefinition purposeDefinition
    ) {
        this.organizationLocation = organizationLocation;
        this.purposeDefinition = purposeDefinition;

        this.id = new OrganizationLocationPurposeId(
                organizationLocation.getId(),
                purposeDefinition.getCode()
        );
    }

    public OrganizationLocationPurposeId getId() {
        return id;
    }

    public OrganizationLocation getOrganizationLocation() {
        return organizationLocation;
    }

    public OrganizationLocationPurposeDefinition getPurposeDefinition() {
        return purposeDefinition;
    }
}