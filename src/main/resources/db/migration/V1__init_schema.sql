CREATE TABLE IF NOT EXISTS schools (
                                       id BIGSERIAL PRIMARY KEY,
                                       name VARCHAR(200) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    circuit VARCHAR(150),
    contact_info VARCHAR(500),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );

