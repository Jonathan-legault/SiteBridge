package com.sitebridge.organization.repository;


import com.sitebridge.organization.entity.OrganizationSequence;
import com.sitebridge.organization.entity.OrganizationSequenceId;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;
import java.util.UUID;

public interface OrganizationSequenceRepository
        extends JpaRepository<OrganizationSequence, OrganizationSequenceId> {

    @Modifying
    @Query(
            value = """
                INSERT IGNORE INTO organization_sequences
                    (organization_id, sequence_code, next_value)
                VALUES
                    (:organizationId, :sequenceCode, 1)
                """,
            nativeQuery = true
    )
    void ensureSequenceExists(
            @Param("organizationId") UUID organizationId,
            @Param("sequenceCode") String sequenceCode
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT sequence
            FROM OrganizationSequence sequence
            WHERE sequence.organizationId = :organizationId
                AND sequence.sequenceCode = :sequenceCode
            """)
    Optional<OrganizationSequence> findForUpdate(
            @Param("organizationId") UUID organizationId,
            @Param("sequenceCode") String sequenceCode
    );
}
