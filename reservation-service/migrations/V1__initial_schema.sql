CREATE TYPE reservation_status AS ENUM (
    'PENDING',
    'CONFIRMED',
    'CANCELLED'
);

CREATE TABLE IF NOT EXISTS reservations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID NOT NULL,
    availability_slot_id UUID NOT NULL,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    party_size INT NOT NULL CHECK (party_size > 0),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    scheduled_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

/* Não foram criadas foreign keys para restaurant_id e availability_slot_id pois
   fazem parte de bases de dados externas ao sistema de reservas*/

CREATE INDEX idx_reservations_restaurant_id
    ON reservations (restaurant_id);

CREATE INDEX idx_reservations_status
    ON reservations (status);

CREATE INDEX idx_reservations_scheduled_at
    ON reservations (scheduled_at);