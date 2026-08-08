package com.sitebridge.authentication.controller;

import com.sitebridge.authentication.dto.AuthenticationResponse;
import com.sitebridge.authentication.dto.LoginRequest;
import com.sitebridge.authentication.dto.RegisterOrganizationRequest;
import com.sitebridge.authentication.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sitebridge.authentication.service.AuthenticationService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    private final RegistrationService registrationService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(
            RegistrationService registrationService,
            AuthenticationService authenticationService
    ) {
        this.registrationService = registrationService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> registerOrganization(
            @Valid @RequestBody RegisterOrganizationRequest request
            ){
        registrationService.registerOrganization(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @Valid @RequestBody LoginRequest request
    ){
        AuthenticationResponse response =
                authenticationService.login(request);

        return ResponseEntity.ok(response);
    }
}
