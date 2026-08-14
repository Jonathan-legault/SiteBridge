package com.sitebridge.employee.controller;

import com.sitebridge.employee.dto.CreateEmployeeRequest;
import com.sitebridge.employee.dto.EmployeeResponse;
import com.sitebridge.employee.dto.UpdateEmployeeRequest;
import com.sitebridge.employee.dto.UpdateEmployementStatusRequest;
import com.sitebridge.employee.service.EmployeeService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService
    ) {
        this.employeeService = employeeService;
    }


    @RolesAllowed("ORGANIZATION_ADMIN")
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request,
            JwtAuthenticationToken authentication
    ) {

        String organizationClaim =
                authentication.getToken()
                        .getClaimAsString("organizationId");

        UUID organizationId =
                UUID.fromString(organizationClaim);

        EmployeeResponse response =
                employeeService.createEmployee(
                        organizationId,
                        request
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployee(
            JwtAuthenticationToken authentication
    ) {

        String organizationClaim =
                authentication.getToken()
                        .getClaimAsString("organizationId");

        UUID organizationId =
                UUID.fromString(organizationClaim);

        return ResponseEntity.ok(
                employeeService.getAllEmployees(
                        organizationId
                )
        );
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeResponse> getEmployee(
            @PathVariable UUID employeeId,
            JwtAuthenticationToken authentication
    ) {

        String organizationClaim =
                authentication.getToken()
                        .getClaimAsString("organizationId");

        UUID organizationId =
                UUID.fromString(organizationClaim);

        return ResponseEntity.ok(
                employeeService.getEmployee(
                        organizationId,
                        employeeId
                        )
        );
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable UUID employeeId,
            @Valid @RequestBody UpdateEmployeeRequest request,
            JwtAuthenticationToken authentication
            ) {

        String organizationClaim =
                authentication.getToken()
                        .getClaimAsString("organizationId");

        UUID organizationId =
                UUID.fromString(organizationClaim);

        return ResponseEntity.ok(
                employeeService.updateEmployee(
                organizationId,
                employeeId,
                request)
        );

    }

    @PatchMapping("/{employeeId}/status")
    public ResponseEntity<EmployeeResponse> updateEmploymentStatus(
            @PathVariable UUID employeeId,
            @Valid @RequestBody UpdateEmployementStatusRequest request,
            JwtAuthenticationToken authentication
            ) {

        String organizationClaim =
                authentication.getToken()
                        .getClaimAsString("organizationId");

        UUID organizationId =
                UUID.fromString(organizationClaim);

        return ResponseEntity.ok(
                employeeService.updateEmploymentStatus(
                organizationId,
                employeeId,
                request
                )
        );
    }
}