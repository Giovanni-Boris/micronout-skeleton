-- liquibase formatted sql
-- changeset dev:2024-03-001
-- context: 2024

CREATE TABLE IF NOT EXISTS user_roles (
                                          user_id BIGINT NOT NULL,
                                          role_name VARCHAR(50) NOT NULL,
    granted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    granted_by VARCHAR(100),

    PRIMARY KEY (user_id, role_name),
    CONSTRAINT fk_user_roles_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS idx_user_roles_user_id ON user_roles(user_id);
CREATE INDEX IF NOT EXISTS idx_user_roles_role_name ON user_roles(role_name);

COMMENT ON TABLE user_roles IS 'Tabla de roles asignados a usuarios';
COMMENT ON COLUMN user_roles.role_name IS 'Nombre del rol (ADMIN, USER, MODERATOR, etc.)';

-- rollback DROP TABLE user_roles;