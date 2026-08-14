package com.sitebridge.employee.dto;

import com.sitebridge.employee.entity.EmploymentStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateEmployementStatusRequest(
        @NotNull
        EmploymentStatus employmentStatus
){
}
