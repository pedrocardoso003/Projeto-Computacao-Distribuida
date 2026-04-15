CREATE TABLE IF NOT EXISTS processed_events (
    event_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_type VARCHAR(50) NOT NULL,
    processed_at TIMESTAMPTZ
);