-- liquibase formatted sql
-- changeset dev:2025-02-001
-- context: 2025

CREATE TABLE IF NOT EXISTS user_audit_log (
                                              id BIGSERIAL PRIMARY KEY,
                                              user_id BIGINT NOT NULL,
                                              action_type VARCHAR(50) NOT NULL,
    action_details JSONB,
    ip_address VARCHAR(45),
    user_agent TEXT,
    performed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_audit_log_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS idx_user_audit_log_user_id ON user_audit_log(user_id);
CREATE INDEX IF NOT EXISTS idx_user_audit_log_action_type ON user_audit_log(action_type);
CREATE INDEX IF NOT EXISTS idx_user_audit_log_performed_at ON user_audit_log(performed_at);

COMMENT ON TABLE user_audit_log IS 'Registro de auditoría de acciones de usuarios';
COMMENT ON COLUMN user_audit_log.action_type IS 'Tipo de acción (LOGIN, LOGOUT, PROFILE_UPDATE, etc.)';

-- rollback DROP TABLE user_audit_log;