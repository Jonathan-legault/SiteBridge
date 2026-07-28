package com.sitebridge.role.repository;

import com.sitebridge.role.RoleName;
import com.sitebridge.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Byte> {

    Optional<Role> findByName(RoleName name);

    boolean existsByName(RoleName name);
}
