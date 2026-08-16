package com.sitebridge.organization.location.purpose.repository;

import com.sitebridge.organization.location.purpose.OrganizationLocationPurposeCode;
import com.sitebridge.organization.location.purpose.entity.OrganizationLocationPurpose;
import com.sitebridge.organization.location.purpose.entity.OrganizationLocationPurposeId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrganizationLocationPurposeRepository
        extends JpaRepository<
        OrganizationLocationPurpose,
        OrganizationLocationPurposeId
        > {

    List<OrganizationLocationPurpose>
    findAllByOrganizationLocationId(
            UUID organizationLocationId
    );

    boolean existsByOrganizationLocationIdAndPurposeDefinitionCode(
            UUID organizationLocationId,
            OrganizationLocationPurposeCode purposeCode
    );

    long countByPurposeDefinitionCodeAndOrganizationLocationOrganizationId(
            OrganizationLocationPurposeCode purposeCode,
            UUID organizationId
    );
}