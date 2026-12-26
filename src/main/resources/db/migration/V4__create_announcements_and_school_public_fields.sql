ALTER TABLE schools
    ADD COLUMN IF NOT EXISTS motto VARCHAR(200),
    ADD COLUMN IF NOT EXISTS address VARCHAR(300),
    ADD COLUMN IF NOT EXISTS logo_url VARCHAR(500),
    ADD COLUMN IF NOT EXISTS term_dates TEXT;

CREATE TABLE IF NOT EXISTS announcements (
                                             id BIGSERIAL PRIMARY KEY,
                                             title VARCHAR(250) NOT NULL,
    content TEXT NOT NULL,
    publish_date DATE NOT NULL,
    expiry_date DATE,
    school_id BIGINT NOT NULL REFERENCES schools(id),
    created_by BIGINT REFERENCES users(id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );