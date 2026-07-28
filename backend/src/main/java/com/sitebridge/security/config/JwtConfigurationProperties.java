package com.sitebridge.security.config;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "sitebridge.security.jwt")
public record JwtConfigurationProperties(
    String secret,
    String issuer,
    long accessTokenExpiration
) {
}
