-- liquibase formatted sql
-- changeset dev:2024-02-001
-- context: 2024

ALTER TABLE users
    ADD COLUMN IF NOT EXISTS profile_picture_url VARCHAR(255),
    ADD COLUMN IF NOT EXISTS phone_number VARCHAR(20),
    ADD COLUMN IF NOT EXISTS date_of_birth DATE,
    ADD COLUMN IF NOT EXISTS bio TEXT;

COMMENT ON COLUMN users.profile_picture_url IS 'URL de la foto de perfil';
COMMENT ON COLUMN users.phone_number IS 'Número de teléfono del usuario';
COMMENT ON COLUMN users.date_of_birth IS 'Fecha de nacimiento del usuario';
COMMENT ON COLUMN users.bio IS 'Biografía o descripción del usuario';

-- rollback ALTER TABLE users
-- rollback DROP COLUMN profile_picture_url,
-- rollback DROP COLUMN phone_number,
-- rollback DROP COLUMN date_of_birth,
-- rollback DROP COLUMN bio;