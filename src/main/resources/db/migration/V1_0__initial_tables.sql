CREATE SCHEMA IF NOT EXISTS db_schema;

-- Services
CREATE TABLE db_schema.services (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE
);

-- Features
CREATE TABLE db_schema.features (
    id         SERIAL PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    path       TEXT NOT NULL,
    service_id INTEGER NOT NULL,
    type       VARCHAR(20),

    FOREIGN KEY (service_id)
        REFERENCES db_schema.services(id)
);

-- User Type
CREATE TABLE db_schema.user_type (
     id   SERIAL PRIMARY KEY,
     name VARCHAR(20) NOT NULL UNIQUE
);

-- User Type Feature Mapping
CREATE TABLE db_schema.user_type_feature_mapping (
     id           SERIAL PRIMARY KEY,
     user_type_id INTEGER NOT NULL,
     feature_id   INTEGER NOT NULL,

     FOREIGN KEY (user_type_id)
         REFERENCES db_schema.user_type(id),

     FOREIGN KEY (feature_id)
         REFERENCES db_schema.features(id)
);

-- Roles
CREATE TABLE db_schema.roles (
     id           SERIAL PRIMARY KEY,
     name         VARCHAR(20) NOT NULL UNIQUE,
     user_type_id INTEGER NOT NULL,

     FOREIGN KEY (user_type_id)
         REFERENCES db_schema.user_type(id)
);

-- Role Feature Mapping
CREATE TABLE db_schema.role_feature_mapping (
    id         SERIAL PRIMARY KEY,
    role_id    INTEGER NOT NULL,
    feature_id INTEGER NOT NULL,

    FOREIGN KEY (role_id)
        REFERENCES db_schema.roles(id),

    FOREIGN KEY (feature_id)
        REFERENCES db_schema.features(id)
);

-- Users
CREATE TABLE db_schema.users
(
    id SERIAL PRIMARY KEY,
    username VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    contact_number VARCHAR(15) UNIQUE,
    password VARCHAR(100),
    login_date TIMESTAMP,
    user_type_id INTEGER NOT NULL,
    role_id INTEGER NOT NULL,
    created_by INTEGER,
    updated_by INTEGER,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE,

    FOREIGN KEY (role_id)
        REFERENCES db_schema.roles(id),

    FOREIGN KEY (user_type_id)
        REFERENCES db_schema.user_type(id)
);


-- refresh token
CREATE TABLE db_schema.refresh_token
(
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL UNIQUE,
    token VARCHAR(50) NOT NULL,

    FOREIGN KEY (user_id)
        REFERENCES db_schema.users(id)
        ON DELETE CASCADE
);