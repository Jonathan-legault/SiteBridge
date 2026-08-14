package com.sitebridge.organization.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sequence_definitions")
public class SequenceDefinition {

    @Id
    @Column(name = "code", nullable = false, length = 50)
    private String code;

    @Column(name = "prefix", nullable = false, unique = true, length = 50)
    private String prefix;

    @Column(name = "description", nullable = false, length = 100)
    private String description;

    protected SequenceDefinition() {
        // Required by JPA
    }

    public String getCode() {
        return code;
    }

    public String getPrefix() {
        return prefix;
    }

    public String getDescription() {
        return description;
    }
}
