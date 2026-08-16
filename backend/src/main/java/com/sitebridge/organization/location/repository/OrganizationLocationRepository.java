package com.sitebridge.organization.location.repository;

import com.sitebridge.organization.location.OrganizationLocationStatus;
import com.sitebridge.organization.location.entity.OrganizationLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrganizationLocationRepository
        extends JpaRepository<OrganizationLocation, UUID> {

    List<OrganizationLocation> findAllByOrganizationId(UUID organizationId);

    List<OrganizationLocation>
    findAllByOrganizationIdAndStatus(
            UUID organizationId,
            OrganizationLocationStatus status
    );

    Optional<OrganizationLocation>
    findByIdAndOrganizationId(
            UUID id,
            UUID organizationId
    );

    long countByOrganizationIdAndStatus(
            UUID organizationId,
            OrganizationLocationStatus status
    );
}