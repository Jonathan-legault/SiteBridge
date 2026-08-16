package com.sitebridge.authentication.service;

import com.sitebridge.authentication.dto.RegisterOrganizationRequest;
import com.sitebridge.common.exception.DuplicateResourceException;
import com.sitebridge.common.exception.ResourceNotFoundException;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.repository.OrganizationRepository;
import com.sitebridge.role.RoleName;
import com.sitebridge.role.entity.Role;
import com.sitebridge.role.repository.RoleRepository;
import com.sitebridge.user.entity.User;
import com.sitebridge.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class RegistrationService {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            OrganizationRepository organizationRepository,
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerOrganization(RegisterOrganizationRequest request) {

        String organizationName =
                request.organizationName().trim();

        String organizationCode =
                request.organizationCode()
                        .trim()
                        .toUpperCase(Locale.ROOT);

        String organizationPhone =
                request.organizationPhone().trim();

        String organizationEmail =
                request.organizationEmail()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        String website = normalizeOptional(request.website());

        String firstName =
                request.firstName().trim();

        String lastName =
                request.lastName().trim();

        String email =
                request.email()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        validateOrganizationNameAvailable(organizationName);
        validateOrganizationCodeAvailable(organizationCode);
        validateEmailAvailable(email);

        Role administratorRole = roleRepository
                .findByName(RoleName.ORGANIZATION_ADMIN)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Required role ORGANIZATION_ADMIN was not found."
                        )
                );

        Organization organization = new Organization(
                organizationName,
                organizationCode,
                organizationPhone,
                organizationEmail,
                website
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        User user = new User(
                savedOrganization,
                firstName,
                lastName,
                email,
                passwordEncoder.encode(request.password())
        );

        user.addRole(administratorRole);

        return userRepository.save(user);
    }

    private void validateEmailAvailable(String email) {

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateResourceException(
                    "A user with this email already exists."
            );
        }
    }

    private void validateOrganizationCodeAvailable(String code) {

        if (organizationRepository.existsByCodeIgnoreCase(code)) {
            throw new DuplicateResourceException(
                    "An organization with this code already exists."
            );
        }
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

    private void validateOrganizationNameAvailable(String name) {

        if (organizationRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateResourceException(
                    "An organization with this name already exists."
            );
        }
    }
}