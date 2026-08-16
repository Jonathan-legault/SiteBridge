-- ==========================================================
-- SiteBridge
-- V1 - Initial Identity Schema
-- ==========================================================

CREATE TABLE organizations (
                               id BINARY(16) NOT NULL,

                               name VARCHAR(150) NOT NULL,
                               code VARCHAR(10) NOT NULL,

                               main_phone VARCHAR(50) NOT NULL,
                               main_email VARCHAR(255) NOT NULL,
                               website VARCHAR(255) NULL,

                               status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

                               created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
                               updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                   ON UPDATE CURRENT_TIMESTAMP(6),

                               CONSTRAINT pk_organizations PRIMARY KEY (id),
                               CONSTRAINT uk_organizations_code UNIQUE (code)
);

CREATE TABLE roles (
                       id TINYINT UNSIGNED NOT NULL,
                       name VARCHAR(50) NOT NULL,
                       description VARCHAR(255),

                       CONSTRAINT pk_roles
                           PRIMARY KEY (id),

                       CONSTRAINT uq_roles_name
                           UNIQUE (name)
);

CREATE TABLE users (
                       id BINARY(16) NOT NULL,

                       organization_id BINARY(16) NOT NULL,

                       first_name VARCHAR(100) NOT NULL,
                       last_name VARCHAR(100) NOT NULL,

                       email VARCHAR(255) NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,

                       enabled BOOLEAN NOT NULL DEFAULT TRUE,

                       created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
                       updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                           ON UPDATE CURRENT_TIMESTAMP(6),

                       CONSTRAINT pk_users PRIMARY KEY (id),

                       CONSTRAINT fk_users_organization
                           FOREIGN KEY (organization_id)
                               REFERENCES organizations(id),

                       CONSTRAINT uq_users_email UNIQUE (email)
);

CREATE TABLE user_roles (
                            user_id BINARY(16) NOT NULL,
                            role_id TINYINT UNSIGNED NOT NULL,

                            CONSTRAINT pk_user_roles
                                PRIMARY KEY (user_id, role_id),

                            CONSTRAINT fk_user_roles_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE,

                            CONSTRAINT fk_user_roles_role
                                FOREIGN KEY (role_id)
                                    REFERENCES roles(id)
);