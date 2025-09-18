-- V1__init.sql

-- BaseModel is abstract, so no table for it.
-- All entities inherit id (BIGSERIAL) and is_deleted (BOOLEAN).

-- =====================================================
-- ROLE TABLE
-- =====================================================
CREATE TABLE role (
    id BIGSERIAL PRIMARY KEY,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    value VARCHAR(255) NOT NULL
);

-- =====================================================
-- USER TABLE
-- =====================================================
CREATE TABLE user_details (
    id BIGSERIAL PRIMARY KEY,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    hashed_password VARCHAR(255) NOT NULL,
    is_email_verified BOOLEAN NOT NULL DEFAULT FALSE
);

-- =====================================================
-- USER <-> ROLE (MANY TO MANY)
-- =====================================================
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES user_details (id) ON DELETE CASCADE,
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES role (id) ON DELETE CASCADE
);

-- =====================================================
-- TOKEN TABLE
-- =====================================================
CREATE TABLE token (
    id BIGSERIAL PRIMARY KEY,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    value VARCHAR(255) NOT NULL,
    user_id BIGINT,
    created_at BIGINT NOT NULL,
    expiry_at BIGINT NOT NULL,
    CONSTRAINT fk_token_user FOREIGN KEY (user_id) REFERENCES user_details (id) ON DELETE CASCADE
);
