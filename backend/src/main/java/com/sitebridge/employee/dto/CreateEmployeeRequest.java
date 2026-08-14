package com.sitebridge.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateEmployeeRequest(

        @Size(max = 100)
        String externalEmployeeNumber,

        @NotBlank
        @Size(max = 100)
        String firstName,

        @NotBlank
        @Size(max = 100)
        String lastName,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 50)
        String phone,

        @Size(max = 150)
        String jobTitle,

        LocalDate hireDate

) {
}