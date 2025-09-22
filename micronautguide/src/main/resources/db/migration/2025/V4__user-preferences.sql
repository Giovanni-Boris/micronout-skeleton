-- liquibase formatted sql
-- changeset dev:2025-01-001
-- context: 2025

CREATE TABLE IF NOT EXISTS user_preferences (
                                                user_id BIGINT PRIMARY KEY,
                                                language VARCHAR(10) DEFAULT 'en',
    timezone VARCHAR(50) DEFAULT 'UTC',
    email_notifications BOOLEAN DEFAULT true,
    push_notifications BOOLEAN DEFAULT false,
    theme VARCHAR(20) DEFAULT 'light',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_user_preferences_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );

COMMENT ON TABLE user_preferences IS 'Preferencias de configuración de usuarios';

-- Insertar preferencias por defecto para usuarios existentes
INSERT INTO user_preferences (user_id)
SELECT id FROM users
    ON CONFLICT (user_id) DO NOTHING;

-- rollback DROP TABLE user_preferences;