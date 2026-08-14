package com.sitebridge.organization.repository;

import com.sitebridge.organization.entity.SequenceDefinition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SequenceDefinitionRepository
        extends JpaRepository<SequenceDefinition, String> {
}
