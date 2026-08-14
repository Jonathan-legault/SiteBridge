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
import java.util.UUID;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    public List<OrganizationResponse> findAll(){
        return organizationRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OrganizationResponse findById(UUID id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found."));

        return toResponse(organization);
    }

    public OrganizationResponse create(CreateOrganizationRequest request) {

        String name = request.name().trim();
        String slug = request.slug()
                .trim()
                .toLowerCase();

        String code = request.code()
                .trim()
                .toUpperCase();

        if (organizationRepository.existsBySlugIgnoreCase(slug)) {
            throw new DuplicateResourceException(
                    "An organization with this slug already exists."
            );
        }

        if (organizationRepository.existsByCodeIgnoreCase(code)) {
            throw new DuplicateResourceException(
                    "An organization with this code already exists."
            );
        }

        if (organizationRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateResourceException(
                    "An organization with this name already exists."
            );
        }

        Organization organization = new Organization(
                name,
                slug,
                code
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        return toResponse(savedOrganization);
    }

    private OrganizationResponse toResponse(Organization organization) {
        return new OrganizationResponse(
                organization.getId(),
                organization.getName(),
                organization.getSlug(),
                organization.getCode(),
                organization.getCreatedAt(),
                organization.getUpdatedAt()
        );
    }

    public OrganizationResponse update(
            UUID id,
            UpdateOrganizationRequest request
    ) {
        Organization organization= organizationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found."));

        boolean slugChanged =
                !organization.getSlug().equals(request.slug());

        if (slugChanged && organizationRepository.existsBySlug(request.slug())) {
            throw new DuplicateResourceException(
                    "An organization with this slug already exists."
            );
        }

        organization.setName(request.name());;
        organization.setSlug(request.slug());

        Organization updatedOrganization =
                organizationRepository.save(organization);

        return toResponse(updatedOrganization);
    }

    public void delete(UUID id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        organizationRepository.delete(organization);
    }
}
