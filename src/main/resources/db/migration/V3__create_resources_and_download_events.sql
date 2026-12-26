CREATE TABLE IF NOT EXISTS resources (
                                         id BIGSERIAL PRIMARY KEY,
                                         title VARCHAR(250) NOT NULL,
    description TEXT,
    grade INTEGER NOT NULL,
    subject VARCHAR(150) NOT NULL,
    year INTEGER NOT NULL,
    scope VARCHAR(50) NOT NULL,
    school_id BIGINT REFERENCES schools(id),
    file_reference VARCHAR(500) NOT NULL,
    file_type VARCHAR(100),
    file_size BIGINT,
    uploaded_by BIGINT REFERENCES users(id),
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS download_events (
                                               id BIGSERIAL PRIMARY KEY,
                                               resource_id BIGINT NOT NULL REFERENCES resources(id),
    school_id BIGINT REFERENCES schools(id),
    user_role VARCHAR(50) NOT NULL,
    downloaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );