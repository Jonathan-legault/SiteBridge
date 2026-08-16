package com.sitebridge.organization.dto;

import jakarta.validation.constraints.Email;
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
        String code,

        @NotBlank(message = "Organization phone is required.")
        @Size(
                max = 50,
                message = "Organization phone cannot exceed 50 characters."
        )
        String mainPhone,

        @NotBlank(message = "Organization email is required.")
        @Email(message = "Organization email must be valid.")
        @Size(
                max = 255,
                message = "Organization email cannot exceed 255 characters."
        )
        String mainEmail,

        @Size(
                max = 255,
                message = "Website cannot exceed 255 characters."
        )
        String website

) {
}