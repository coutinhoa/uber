CREATE TABLE IF NOT EXISTS T_TRIP (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    origin_latitude DOUBLE PRECISION NOT NULL,
    origin_longitude DOUBLE PRECISION NOT NULL,
    destination_latitude DOUBLE PRECISION NOT NULL,
    destination_longitude DOUBLE PRECISION NOT NULL,
    total_cost NUMERIC(12,2) NOT NULL,
    distance NUMERIC(10,3) NOT NULL,
    created_at TIMESTAMP DEFAULT now(),

    CONSTRAINT fk_trip_user
    FOREIGN KEY (user_id)
    REFERENCES T_USER(id)
    ON DELETE CASCADE
    );