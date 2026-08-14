package com.sitebridge.user.repository;

import com.sitebridge.user.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    @EntityGraph(attributePaths = {"roles", "organization"})
    Optional<User> findByEmailIgnoreCase(String email);

    @EntityGraph(attributePaths = {"roles", "organization"})
    Optional<User> findWithRolesandOrganizationById(UUID id);

    @EntityGraph(attributePaths = {"roles", "organization"})
    List<User> findAllByOrganizationId(UUID organizationId);

    boolean existsByEmailIgnoreCase(String email);
}