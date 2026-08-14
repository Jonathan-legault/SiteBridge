package com.sitebridge.organization.entity;


import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class OrganizationSequenceId implements Serializable {

    private UUID organizationId;
    private String sequenceCode;

    protected OrganizationSequenceId() {
        // Required by JPA
    }

    public OrganizationSequenceId(
            UUID organizationId,
            String sequenceCode
    ) {
        this.organizationId = organizationId;
        this.sequenceCode = sequenceCode;
    }

    public UUID getOrganizationId() {
        return organizationId;
    }

    public String getSequenceCode() {
        return sequenceCode;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof OrganizationSequenceId that)) {
            return false;
        }

        return Objects.equals(organizationId, that.organizationId)
                && Objects.equals(sequenceCode, that.sequenceCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                organizationId,
                sequenceCode
        );
    }
}
