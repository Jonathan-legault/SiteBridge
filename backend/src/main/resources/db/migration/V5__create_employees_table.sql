CREATE TABLE employees (
                           id BINARY(16) NOT NULL,

                           organization_id BINARY(16) NOT NULL,
                           user_id BINARY(16) NULL,

                           employee_number VARCHAR(50) NOT NULL,
                           external_employee_number VARCHAR(100) NULL,

                           first_name VARCHAR(100) NOT NULL,
                           last_name VARCHAR(100) NOT NULL,

                           email VARCHAR(255) NULL,
                           phone VARCHAR(50) NULL,
                           job_title VARCHAR(150) NULL,

                           employment_status VARCHAR(30) NOT NULL,

                           hire_date DATE NULL,
                           termination_date DATE NULL,

                           created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
                           updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                               ON UPDATE CURRENT_TIMESTAMP(6),

                           CONSTRAINT pk_employees
                               PRIMARY KEY (id),

                           CONSTRAINT fk_employees_organization
                               FOREIGN KEY (organization_id)
                                   REFERENCES organizations(id),

                           CONSTRAINT fk_employees_user
                               FOREIGN KEY (user_id)
                                   REFERENCES users(id)
                                   ON DELETE SET NULL,

                           CONSTRAINT uq_employees_organization_employee_number
                               UNIQUE (organization_id, employee_number),

                           CONSTRAINT uq_employees_organization_external_employee_number
                               UNIQUE (organization_id, external_employee_number),

                           CONSTRAINT uq_employees_user
                               UNIQUE (user_id)
);

CREATE INDEX idx_employees_organization
    ON employees (organization_id);

CREATE INDEX idx_employees_name
    ON employees (organization_id, last_name, first_name);

CREATE INDEX idx_employees_status
    ON employees (organization_id, employment_status);