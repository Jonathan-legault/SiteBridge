package com.sitebridge.organization.service;

import org.springframework.test.context.ActiveProfiles;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.repository.OrganizationRepository;
import com.sitebridge.organization.repository.OrganizationSequenceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class BusinessIdentifierServiceIntegrationTest {

    @Autowired
    private BusinessIdentifierService businessIdentifierService;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private OrganizationSequenceRepository organizationSequenceRepository;

    @Test
    void shouldGenerateSequentialEmployeeIdentifiers() {

        Organization organization = new Organization(
                "Identifier Test Company",
                "ITC",
                "403-555-0100",
                "identifier.test@example.com",
                null
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        String firstIdentifier =
                businessIdentifierService.generate(
                        savedOrganization.getId(),
                        "EMPLOYEE"
                );

        String secondIdentifier =
                businessIdentifierService.generate(
                        savedOrganization.getId(),
                        "EMPLOYEE"
                );

        assertEquals(
                "ITC-EMP-0001",
                firstIdentifier
        );

        assertEquals(
                "ITC-EMP-0002",
                secondIdentifier
        );
    }

    @Test
    void shouldGenerateUniqueIdentifiersConcurrently() throws Exception {

        Organization organization = new Organization(
                "Concurrent Test Company",
                "CTC",
                "403-555-0101",
                "concurrent.test@example.com",
                null
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        ExecutorService executorService =
                Executors.newFixedThreadPool(2);

        Callable<String> task = () ->
                businessIdentifierService.generate(
                        savedOrganization.getId(),
                        "EMPLOYEE"
                );

        Future<String> firstFuture =
                executorService.submit(task);

        Future<String> secondFuture =
                executorService.submit(task);

        String firstIdentifier = firstFuture.get();
        String secondIdentifier = secondFuture.get();

        executorService.shutdown();

        Set<String> identifiers = Set.of(
                firstIdentifier,
                secondIdentifier
        );

        assertEquals(2, identifiers.size());

        assertTrue(
                identifiers.contains("CTC-EMP-0001")
        );

        assertTrue(
                identifiers.contains("CTC-EMP-0002")
        );
    }
}