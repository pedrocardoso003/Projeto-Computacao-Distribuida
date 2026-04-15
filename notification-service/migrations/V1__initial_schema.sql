CREATE TYPE notification_event_type AS ENUM (
    'RESERVATION_CREATED',
    'RESERVATION_CONFIRMED',
    'RESERVATION_CANCELLED'
);

CREATE TYPE notification_status AS ENUM (
    'PENDING',
    'SENT',
    'FAILED'
);

CREATE TABLE IF NOT EXISTS notifications (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    reservation_id UUID NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    recipient VARCHAR(255) NOT NULL,
    status VARCHAR(255) NOT NULL DEFAULT 'PENDING',
    sent_at TIMESTAMPTZ
);

/* Não foram criadas foreign keys para restaurant_id pois
   faze parte de bases de dados externas ao sistema de reservas*/

CREATE INDEX idx_notifications_reservation_id
    ON notifications (reservation_id);

CREATE INDEX idx_notifications_status
    ON notifications (status);

CREATE INDEX idx_notifications_event_type
    ON notifications (event_type);