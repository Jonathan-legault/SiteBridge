-- ==========================================================
-- SiteBridge
-- V2 - Seed System Roles
-- ==========================================================

INSERT INTO roles (id, name, description)
VALUES
    (
        1,
        'ORGANIZATION_ADMIN',
        'Manages the organization, users, roles, and organization-level settings.'
    ),
    (
        2,
        'PROJECT_MANAGER',
        'Creates and manages projects, assignments, documents, schedules, and reports.'
    ),
    (
        3,
        'FOREMAN',
        'Coordinates field operations, employees, reports, deliveries, and project execution.'
    ),
    (
        4,
        'FIELD_EMPLOYEE',
        'Accesses assigned project information and submits field reports, photos, and delivery updates.'
    );