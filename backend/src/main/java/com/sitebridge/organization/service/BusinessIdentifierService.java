package com.sitebridge.organization.service;

import com.sitebridge.common.exception.ResourceNotFoundException;
import com.sitebridge.organization.entity.Organization;
import com.sitebridge.organization.entity.OrganizationSequence;
import com.sitebridge.organization.entity.SequenceDefinition;
import com.sitebridge.organization.repository.OrganizationRepository;
import com.sitebridge.organization.repository.OrganizationSequenceRepository;
import com.sitebridge.organization.repository.SequenceDefinitionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.UUID;


@Service
public class BusinessIdentifierService {

    private final OrganizationRepository organizationRepository;
    private final SequenceDefinitionRepository sequenceDefinitionRepository;
    private final OrganizationSequenceRepository organizationSequenceRepository;

    public BusinessIdentifierService (
            OrganizationRepository organizationRepository,
            SequenceDefinitionRepository sequenceDefinitionRepository,
            OrganizationSequenceRepository organizationSequenceRepository
    ) {
        this.organizationRepository = organizationRepository;
        this.sequenceDefinitionRepository = sequenceDefinitionRepository;
        this.organizationSequenceRepository = organizationSequenceRepository;
    }

    @Transactional
    public String generate(
            UUID organizationId,
            String sequenceCode
    ) {

        String normalizedSequenceCode = sequenceCode
                .trim()
                .toUpperCase(Locale.ROOT);

        Organization organization = organizationRepository
                .findById(organizationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Organization was not found."
                        )
                );

        SequenceDefinition definition = sequenceDefinitionRepository
                .findById(normalizedSequenceCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sequence definition "
                                        + normalizedSequenceCode
                                        + " was not found."
                        )
                );

        organizationSequenceRepository.ensureSequenceExists(
                organizationId,
                normalizedSequenceCode
        );

        OrganizationSequence sequence =
                organizationSequenceRepository
                        .findForUpdate(
                                organizationId,
                                normalizedSequenceCode
                        )
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Organization sequence could not be initialized"
                                )
                        );

        long reservedValue = sequence.getNextValue();

        sequence.increment();

        organizationSequenceRepository.save(sequence);

        return formatIdentifier(
                organization.getCode(),
                definition.getPrefix(),
                reservedValue
        );
    }

    private String formatIdentifier(
            String organizationCode,
            String prefix,
            long value
    ) {

        return "%s-%s-%04d".formatted(
                organizationCode,
                prefix,
                value
        );
    }
}
