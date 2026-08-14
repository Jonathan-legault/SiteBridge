package com.sitebridge.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateEmployeeRequest(

        @Size(max = 100)
        String externalEmployeeNumber,

        @NotBlank(message = "First name is required.")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required.")
        @Size(max = 100)
        String lastName,

        @Email(message = "Email must be valid.")
        @Size(max = 255)
        String email,

        @Size(max = 50)
        String phone,

        @Size(max = 150)
        String jobTitle,

        LocalDate hireDate



) {

}