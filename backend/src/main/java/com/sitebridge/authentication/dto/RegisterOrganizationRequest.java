package com.sitebridge.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterOrganizationRequest(

        @NotBlank(message = "Organization name is required.")
        @Size(
                max = 150,
                message = "Organization name cannot exceed 150 characters."
        )
        String organizationName,

        @NotBlank(message = "Organization code is required.")
        @Size(
                min = 2,
                max = 10,
                message = "Organization code must be between 2 and 10 characters."
        )
        @Pattern(
                regexp = "^[A-Za-z0-9]+$",
                message = "Organization code may contain only letters and numbers."
        )
        String organizationCode,

        @NotBlank(message = "Organization phone is required.")
        @Size(
                max = 50,
                message = "Organization phone cannot exceed 50 characters."
        )
        String organizationPhone,

        @NotBlank(message = "Organization email is required.")
        @Email(message = "Organization email must be valid.")
        @Size(
                max = 255,
                message = "Organization email cannot exceed 255 characters."
        )
        String organizationEmail,

        @Size(
                max = 255,
                message = "Website cannot exceed 255 characters."
        )
        String website,

        @NotBlank(message = "First name is required.")
        @Size(
                max = 100,
                message = "First name cannot exceed 100 characters."
        )
        String firstName,

        @NotBlank(message = "Last name is required.")
        @Size(
                max = 100,
                message = "Last name cannot exceed 100 characters."
        )
        String lastName,

        @NotBlank(message = "Email is required.")
        @Email(message = "Email must be valid.")
        @Size(
                max = 255,
                message = "Email cannot exceed 255 characters."
        )
        String email,

        @NotBlank(message = "Password is required.")
        @Size(
                min = 8,
                max = 64,
                message = "Password must contain between 8 and 64 characters."
        )
        String password
) {
}