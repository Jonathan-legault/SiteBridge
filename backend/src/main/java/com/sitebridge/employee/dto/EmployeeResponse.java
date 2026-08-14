package com.sitebridge.employee.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record EmployeeResponse(

        UUID id,
        UUID organizationId,
        UUID userId,

        String employeeNumber,
        String externalEmployeeNumber,

        String firstName,
        String lastName,

        String email,
        String phone,
        String jobTitle,

        String employmentStatus,

        LocalDate hireDate,

        Instant createdAt,
        Instant updatedAt

) {
}