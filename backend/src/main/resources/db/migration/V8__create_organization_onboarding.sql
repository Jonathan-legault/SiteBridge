CREATE TABLE organization_onboarding (
                                         organization_id BINARY(16) NOT NULL,

                                         status VARCHAR(30) NOT NULL DEFAULT 'NOT_STARTED',

                                         current_step VARCHAR(100) NULL,

                                         started_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
                                         last_activity_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

                                         expires_at TIMESTAMP(6) NOT NULL,

                                         completed_at TIMESTAMP(6) NULL,

                                         CONSTRAINT pk_organization_onboarding
                                             PRIMARY KEY (organization_id),

                                         CONSTRAINT fk_organization_onboarding_organization
                                             FOREIGN KEY (organization_id)
                                                 REFERENCES organizations(id)
                                                 ON DELETE CASCADE
);

CREATE INDEX idx_organization_onboarding_status
    ON organization_onboarding (status);

CREATE INDEX idx_organization_onboarding_expiration
    ON organization_onboarding (status, expires_at);