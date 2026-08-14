package com.sitebridge.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateOrganizationRequest(

        @NotBlank(message = "Organization name is required.")
        @Size(
                max = 150,
                message = "Organization name cannot exceed 150 characters."
        )
        String name,

        @NotBlank(message = "Organization slug is required.")
        @Size(
                max = 100,
                message = "Organization slug cannot exceed 100 characters."
        )
        String slug,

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
        String code

) {
}