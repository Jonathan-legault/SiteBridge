package com.sitebridge.organization.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateOrganizationRequest(

    @NotBlank( message = "Organization name is required.")
    @Size(
            max = 100,
            message = "Organization slug is required."
    )
    String name,

    @NotBlank(message = "Organization slug is required.")
    @Size(
            max = 100,
            message = "Organization slug cannot exceed 100 character."
    )
    String slug
) {
}
