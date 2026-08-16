package com.sitebridge.organization.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateOrganizationRequest(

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