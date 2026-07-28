package com.sitebridge.user.entity;


import com.sitebridge.organization.entity.Organization;
import com.sitebridge.role.entity.Role;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "organization_id",
            nullable = false
    )
    private Organization organization;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "enabled",nullable = false)
    private boolean enabled = true;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
            )
    private Set<Role> roles = new HashSet<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected User() {
        //Required by JPA
    }

    public User(
            Organization organization,
            String firstName,
            String lastName,
            String email,
            String passwordHash
    ) {
      this.organization = Objects.requireNonNull(
              organization,
              "Organization is required."
      );
      this.firstName = Objects.requireNonNull(
              firstName,
              "First name is required."
      );
      this.lastName = Objects.requireNonNull(
              lastName,
              "Last name is required."
      );
      this.email = Objects.requireNonNull(
              email,
              "Email is required."
      );
      this.passwordHash = Objects.requireNonNull(
              passwordHash,
              "Password hash is required"
      );
    }

    public UUID getId() {
        return id;
    }

    public Organization getOrganization() {
        return organization;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return  passwordHash;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public Set<Role> getRoles() {
        return Set.copyOf(roles);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void addRole(Role role) {
        roles.add(
                Objects.requireNonNull(
                        role,
                        "Role is required."
                )
        );
    }

    public void removeRole(Role role) {
        roles.remove(role);
    }

    public void disable() {
        enabled = false;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof User user)) {
            return false;
        }

        return id != null && Objects.equals(id, user.id);
    }



    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
