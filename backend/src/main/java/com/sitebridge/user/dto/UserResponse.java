package com.sitebridge.user.dto;


import java.util.Set;
import java.util.UUID;

public record UserResponse (
        UUID id,
        UUID organizationID,
        String firstName,
        String lastName,
        String email,
        boolean enabled,
        Set<String> roles
){

}
