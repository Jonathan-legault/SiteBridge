package com.sitebridge.employee.entity;

import com.sitebridge.organization.entity.Organization;
import com.sitebridge.user.entity.User;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(name = "employee_number", nullable = false, length = 50)
    private String employeeNumber;

    @Column(name = "external_employee_number", length = 100)
    private String externalEmployeeNumber;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "phone", length = 50)
    private String phone;

    @Column(name = "job_title", length = 150)
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_status", nullable = false, length = 30)
    private EmploymentStatus employmentStatus;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Employee() {
    }

    public Employee(
            Organization organization,
            String employeeNumber,
            String externalEmployeeNumber,
            String firstName,
            String lastName,
            String email,
            String phone,
            String jobTitle,
            EmploymentStatus employmentStatus,
            LocalDate hireDate
    ) {
        this.organization = organization;
        this.employeeNumber = employeeNumber;
        this.externalEmployeeNumber = externalEmployeeNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.jobTitle = jobTitle;
        this.employmentStatus = employmentStatus;
        this.hireDate = hireDate;
    }

    public UUID getId() {
        return id;
    }

    public Organization getOrganization() {
        return organization;
    }

    public User getUser() {
        return user;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getExternalEmployeeNumber() {
        return externalEmployeeNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void linkUser(User user) {
        this.user = user;
    }

    public void changeEmploymentStatus(
            EmploymentStatus employmentStatus
    ) {
        this.employmentStatus = employmentStatus;
    }

    public void updateProfile(
            String externalEmployeeNumber,
            String firstName,
            String lastName,
            String email,
            String phone,
            String jobTitle,
            LocalDate hireDate
    ) {
        this.externalEmployeeNumber = externalEmployeeNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.jobTitle = jobTitle;
        this.hireDate = hireDate;
    }
}