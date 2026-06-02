CREATE TABLE short_urls (
    id UUID PRIMARY KEY,
    original_url TEXT NOT NULL,
    short_code VARCHAR(50) NOT NULL UNIQUE,
    expires_at TIMESTAMP,
    click_count BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    user_id UUID NOT NULL,
    CONSTRAINT fk_short_urls_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
