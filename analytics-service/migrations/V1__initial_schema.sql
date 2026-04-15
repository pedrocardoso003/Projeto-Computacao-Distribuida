CREATE TABLE IF NOT EXISTS restaurant_stats (
    restaurant_id UUID PRIMARY KEY,
    restaurant_name VARCHAR(255),
    total_reservations INT DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);