package com.sitebridge.employee.service;


import com.sitebridge.common.exception.DuplicateResourceException;
import com.sitebridge.common.exception.ResourceNotFoundException;
import com.sitebridge.employee.dto.CreateEmployeeRequest;
import com.sitebridge.employee.dto.EmployeeResponse;
import com.sitebridge.employee.dto.UpdateEmployeeRequest;
import com.sitebridge.employee.dto.UpdateEmployementStatusRequest;
import com.sitebridge.employee.entity.Employee;
import com.sitebridge.employee.entity.EmploymentStatus;
import com.sitebridge.employee.repository.EmployeeRepository;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.repository.OrganizationRepository;
import com.sitebridge.organization.service.BusinessIdentifierService;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final OrganizationRepository organizationRepository;
    private final BusinessIdentifierService businessIdentifierService;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            OrganizationRepository organizationRepository,
            BusinessIdentifierService businessIdentifierService
    ) {
        this.employeeRepository = employeeRepository;
        this.organizationRepository = organizationRepository;
        this.businessIdentifierService = businessIdentifierService;
    }

    @Transactional
    public EmployeeResponse createEmployee(
            UUID organizationId,
            CreateEmployeeRequest request
    ) {

        Organization organization = organizationRepository
                .findById(organizationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Organization was not found."
                        )
                );

        String externalEmployeeNumber =
                normalizeOptional(request.externalEmployeeNumber());

        if (externalEmployeeNumber != null && employeeRepository
                .existsByOrganizationIdAndExternalEmployeeNumberIgnoreCase(
                        organizationId,
                        externalEmployeeNumber
                )) {

            throw new DuplicateResourceException(
                    "An employee with this external employee number already exists."
            );
        }

        String employeeNumber =
                businessIdentifierService.generate(
                        organizationId,
                        "EMPLOYEE"
                );

        Employee employee = new Employee(
                organization,
                employeeNumber,
                externalEmployeeNumber,
                request.firstName().trim(),
                request.lastName().trim(),
                normalizeEmail(request.email()),
                normalizeOptional(request.phone()),
                normalizeOptional(request.jobTitle()),
                EmploymentStatus.ACTIVE,
                request.hireDate()
        );

        Employee savedEmployee =
                employeeRepository.saveAndFlush(employee);

        return toResponse(savedEmployee);
    }

    private EmployeeResponse toResponse(Employee employee) {

        UUID userId = employee.getUser() != null
                ? employee.getUser().getId()
                : null;

        return new EmployeeResponse(
                employee.getId(),
                employee.getOrganization().getId(),
                userId,
                employee.getEmployeeNumber(),
                employee.getExternalEmployeeNumber(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getJobTitle(),
                employee.getEmploymentStatus().name(),
                employee.getHireDate(),
                employee.getCreatedAt(),
                employee.getUpdatedAt()
        );
    }

    public List<EmployeeResponse> getAllEmployees(
            UUID organizationId
    ) {

        return employeeRepository
                .findAllByOrganizationId(organizationId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EmployeeResponse getEmployee(
            UUID organizationId,
            UUID employeeId
    ){

        Employee employee = employeeRepository
                .findByIdAndOrganizationId(
                        employeeId,
                        organizationId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee was not found."
                        )
                );

        return toResponse(employee);
    }


    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        return email
                .trim()
                .toLowerCase(Locale.ROOT);
    }

    private String normalizeOptional(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

    @Transactional
    public EmployeeResponse updateEmployee(
            UUID organizationId,
            UUID employeeId,
            UpdateEmployeeRequest request
    ) {

        Employee employee = employeeRepository
                .findByIdAndOrganizationId(
                        employeeId,
                        organizationId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee was not found."
                        )
                );

        String externalEmployeeNumber =
                normalizeOptional(
                        request.externalEmployeeNumber()
                );

        if (externalEmployeeNumber != null
                && employeeRepository
                .existsByOrganizationIdAndExternalEmployeeNumberIgnoreCaseAndIdNot(
                        organizationId,
                        externalEmployeeNumber,
                        employeeId
                )) {

            throw new DuplicateResourceException(
                    "Another employee already uses this external employee number."
            );
        }

        employee.updateProfile(
                externalEmployeeNumber,
                request.firstName().trim(),
                request.lastName().trim(),
                normalizeEmail(request.email()),
                normalizeOptional(request.phone()),
                normalizeOptional(request.jobTitle()),
                request.hireDate()
        );

        Employee savedEmployee =
                employeeRepository.saveAndFlush(employee);

        return toResponse(savedEmployee);
    }

    @Transactional
    public EmployeeResponse updateEmploymentStatus(
            UUID organizationId,
            UUID employeeId,
            UpdateEmployementStatusRequest request
    ) {

        Employee employee = employeeRepository
                .findByIdAndOrganizationId(
                        employeeId,
                        organizationId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee was not found."
                        )
                );

        Employee savedEmployee =
                employeeRepository.saveAndFlush(employee);

        return toResponse(savedEmployee);
    }




}





