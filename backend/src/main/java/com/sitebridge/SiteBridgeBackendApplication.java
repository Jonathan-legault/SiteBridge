package com.sitebridge;

import com.sitebridge.security.config.JwtConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtConfigurationProperties.class)
public class SiteBridgeBackendApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(SiteBridgeBackendApplication.class, args);
    }

}
