CREATE TABLE organization_locations(
    id BINARY(16) NOT NULL,

    organization_id BINARY(16) NOT NULL,

    name VARCHAR(150) NOT NULL,

    address_line_1 VARCHAR(255) NOT NULL ,
    address_line_2 VARCHAR(255) NULL,

    city VARCHAR(100) NOT NULL,
    province_state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(30) NOT NULL,
    country VARCHAR(100) NOT NULL,

    main_phone VARCHAR(50) NOT NULL,
    main_email VARCHAR(255) NOT NULL,

    timezone VARCHAR(100) NOT NULL,

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                  ON UPDATE CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_organization_locations
                                  PRIMARY KEY (id),

    CONSTRAINT fk_organization_locations_organization
                                  FOREIGN KEY (organization_id)
                                  REFERENCES organizations(id)
                                  ON DELETE CASCADE

);

CREATE INDEX idx_organization_locations_organization
    ON organization_locations (organization_id);

CREATE INDEX idx_organization_locations_status
    ON organization_locations (organization_id, status);