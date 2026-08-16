CREATE TABLE organization_location_purpose_definitions (
                                                           code VARCHAR(50) NOT NULL,
                                                           description VARCHAR(150) NOT NULL,

                                                           CONSTRAINT pk_organization_location_purpose_definitions
                                                               PRIMARY KEY (code)
);

CREATE TABLE organization_location_purposes (
                                                organization_location_id BINARY(16) NOT NULL,
                                                purpose_code VARCHAR(50) NOT NULL,

                                                CONSTRAINT pk_organization_location_purposes
                                                    PRIMARY KEY (
                                                                 organization_location_id,
                                                                 purpose_code
                                                        ),

                                                CONSTRAINT fk_organization_location_purposes_location
                                                    FOREIGN KEY (organization_location_id)
                                                        REFERENCES organization_locations(id)
                                                        ON DELETE CASCADE,

                                                CONSTRAINT fk_organization_location_purposes_definition
                                                    FOREIGN KEY (purpose_code)
                                                        REFERENCES organization_location_purpose_definitions(code)
);

INSERT INTO organization_location_purpose_definitions
(code, description)
VALUES
    ('LEGAL', 'Official legal or registered business address'),
    ('PRIMARY', 'Default operational location for the organization');