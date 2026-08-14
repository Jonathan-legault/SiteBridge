CREATE TABLE sequence_definitions (
                                      code VARCHAR(50) NOT NULL,
                                      prefix VARCHAR(10) NOT NULL,
                                      description VARCHAR(100) NOT NULL,

                                      CONSTRAINT pk_sequence_definitions
                                          PRIMARY KEY (code),

                                      CONSTRAINT uq_sequence_definitions_prefix
                                          UNIQUE (prefix)
);

CREATE TABLE organization_sequences (
                                        organization_id BINARY(16) NOT NULL,
                                        sequence_code VARCHAR(50) NOT NULL,
                                        next_value BIGINT UNSIGNED NOT NULL DEFAULT 1,

                                        CONSTRAINT pk_organization_sequences
                                            PRIMARY KEY (organization_id, sequence_code),

                                        CONSTRAINT fk_organization_sequences_organization
                                            FOREIGN KEY (organization_id)
                                                REFERENCES organizations(id)
                                                ON DELETE CASCADE,

                                        CONSTRAINT fk_organization_sequences_definition
                                            FOREIGN KEY (sequence_code)
                                                REFERENCES sequence_definitions(code)
);