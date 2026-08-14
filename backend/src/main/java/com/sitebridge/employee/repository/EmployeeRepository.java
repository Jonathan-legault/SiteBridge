package com.sitebridge.employee.repository;


import com.sitebridge.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    List<Employee> findAllByOrganizationId(UUID organizationId);

    Optional<Employee> findByIdAndOrganizationId(
            UUID id,
            UUID organizationId
    );

    boolean existsByOrganizationIdAndEmployeeNumber(
            UUID organizationId,
            String employeeNumber
    );

    boolean existsByOrganizationIdAndExternalEmployeeNumberIgnoreCase(
            UUID organizationId,
            String externalEmployeeNumber
    );

    boolean existsByOrganizationIdAndExternalEmployeeNumberIgnoreCaseAndIdNot(
            UUID organizationId,
            String externalEmployeeNumber,
            UUID id
    );

    boolean existsByUserId(UUID userId);


}
