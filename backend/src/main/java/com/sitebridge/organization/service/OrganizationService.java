package com.sitebridge.organization.service;

import com.sitebridge.common.exception.DuplicateResourceException;
import com.sitebridge.common.exception.ResourceNotFoundException;
import com.sitebridge.organization.dto.CreateOrganizationRequest;
import com.sitebridge.organization.dto.OrganizationResponse;
import com.sitebridge.organization.dto.UpdateOrganizationRequest;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(
            OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

    public List<OrganizationResponse> findAll() {

        return organizationRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OrganizationResponse findById(UUID id) {

        Organization organization = organizationRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Organization not found."
                        )
                );

        return toResponse(organization);
    }

    public OrganizationResponse create(
            CreateOrganizationRequest request
    ) {

        String name =
                request.name().trim();

        String code =
                request.code()
                        .trim()
                        .toUpperCase(Locale.ROOT);

        String mainPhone =
                request.mainPhone().trim();

        String mainEmail =
                request.mainEmail()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        String website =
                normalizeOptional(request.website());

        if (organizationRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateResourceException(
                    "An organization with this name already exists."
            );
        }

        if (organizationRepository.existsByCodeIgnoreCase(code)) {
            throw new DuplicateResourceException(
                    "An organization with this code already exists."
            );
        }

        Organization organization = new Organization(
                name,
                code,
                mainPhone,
                mainEmail,
                website
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        return toResponse(savedOrganization);
    }

    public OrganizationResponse update(
            UUID id,
            UpdateOrganizationRequest request
    ) {

        Organization organization = organizationRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Organization not found."
                        )
                );

        String mainPhone =
                request.mainPhone().trim();

        String mainEmail =
                request.mainEmail()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        String website =
                normalizeOptional(request.website());

        organization.setMainPhone(mainPhone);
        organization.setMainEmail(mainEmail);
        organization.setWebsite(website);

        Organization updatedOrganization =
                organizationRepository.save(organization);

        return toResponse(updatedOrganization);
    }

    private OrganizationResponse toResponse(
            Organization organization
    ) {

        return new OrganizationResponse(
                organization.getId(),
                organization.getName(),
                organization.getCode(),
                organization.getMainPhone(),
                organization.getMainEmail(),
                organization.getWebsite(),
                organization.getStatus(),
                organization.getCreatedAt(),
                organization.getUpdatedAt()
        );
    }

    private String normalizeOptional(String value) {

        if (value == null) {
            return null;
        }

        String trimmed = value.trim();

        return trimmed.isEmpty()
                ? null
                : trimmed;
    }
}