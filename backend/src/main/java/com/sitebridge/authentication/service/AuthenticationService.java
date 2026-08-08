package com.sitebridge.authentication.service;


import com.sitebridge.authentication.dto.AuthenticationResponse;
import com.sitebridge.authentication.dto.LoginRequest;
import com.sitebridge.security.config.JwtConfigurationProperties;
import com.sitebridge.security.jwt.JwtService;
import com.sitebridge.user.entity.User;
import com.sitebridge.user.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final JwtConfigurationProperties jwtProperties;

    public AuthenticationService(
            AuthenticationManager authenticationManager,
            UserRepository userRepository,
            JwtService jwtService,
            JwtConfigurationProperties jwtProperties
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
    }

    public AuthenticationResponse login(LoginRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email,
                        request.password()
                )
        );

        User user = userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(user);

        Set<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());

        return new AuthenticationResponse(
                accessToken,
                "Bearer",
                jwtProperties.accessTokenExpiration(),
                user.getId(),
                user.getOrganization().getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                roles
        );
    }
}
