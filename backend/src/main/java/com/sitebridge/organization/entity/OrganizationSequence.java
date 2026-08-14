package com.sitebridge.organization.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "organization_sequences")
@IdClass(OrganizationSequenceId.class)
public class OrganizationSequence {

    @Id
    @Column(name = "organization_id", nullable = false)
    private UUID organizationId;

    @Id
    @Column(name = "sequence_code", nullable = false, length = 50)
    private String sequenceCode;

    @Column(name = "next_value",nullable = false)
    private long nextValue;

    protected OrganizationSequence() {
        // Required by JPA
    }

    public OrganizationSequence(
            UUID organizationId,
            String sequenceCode
    ) {
        this.organizationId = organizationId;
        this.sequenceCode = sequenceCode;
        this.nextValue = 1;
    }

    public UUID getOrganizationId() {
        return organizationId;
    }

    public String getSequenceCode() {
        return sequenceCode;
    }

    public long getNextValue() {
        return nextValue;
    }

    public void increment() {
        nextValue++;
    }
}
