package com.sitebridge.organization.location.purpose.repository;

import com.sitebridge.organization.location.purpose.OrganizationLocationPurposeCode;
import com.sitebridge.organization.location.purpose.entity.OrganizationLocationPurposeDefinition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationLocationPurposeDefinitionRepository
        extends JpaRepository<
        OrganizationLocationPurposeDefinition,
        OrganizationLocationPurposeCode
        > {
}