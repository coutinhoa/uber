CREATE TABLE IF NOT EXISTS T_USER (
    id bigserial primary key,
    name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT now()
);