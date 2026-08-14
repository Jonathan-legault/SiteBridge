package com.sitebridge.user.service;


import com.sitebridge.common.exception.DuplicateResourceException;
import com.sitebridge.common.exception.ResourceNotFoundException;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.repository.OrganizationRepository;
import com.sitebridge.role.RoleName;
import com.sitebridge.role.entity.Role;
import com.sitebridge.role.repository.RoleRepository;
import com.sitebridge.user.dto.CreateUserRequest;
import com.sitebridge.user.dto.UserResponse;
import com.sitebridge.user.entity.User;
import com.sitebridge.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final OrganizationRepository organizationRepository;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            OrganizationRepository organizationRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.organizationRepository = organizationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse getCurrentUser(UUID userId) {

        User user = userRepository.findWithRolesandOrganizationById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User was not found"
                        )
                );

        return  toResponse(user);

    }

    public List<UserResponse> getAllUsers(UUID organizationId) {

        return userRepository
                .findAllByOrganizationId(organizationId)
                .stream()
                .map(this::toResponse)
                .toList();

    }

    private UserResponse toResponse(User user) {

        Set<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());

        return new UserResponse(
                user.getId(),
                user.getOrganization().getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.isEnabled(),
                roles
        );
    }

    public UserResponse createUser(
            UUID organizationId,
            CreateUserRequest request
    ) {

        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new DuplicateResourceException(
                    "A user with this email already exists."
            );
        }

        Organization organization = organizationRepository
                .findById(organizationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Organization not found."
                        ));

        Set<Role> roles = request.roles()
                .stream()
                .map(roleName -> {
                    RoleName role = RoleName.valueOf(roleName);

                    return roleRepository.findByName(role)
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Role " + roleName + " was not found."
                                    )
                            );
                })
                .collect(Collectors.toSet());

        User user = new User(
                organization,
                request.firstName(),
                request.lastName(),
                request.email().trim().toLowerCase(),
                passwordEncoder.encode(request.password())
        );

        roles.forEach(user::addRole);

        User savedUser = userRepository.save(user);


        return toResponse(savedUser);
    }



}
