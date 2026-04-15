package pt.ulusofona.cd.events;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import pt.ulusofona.cd.dto.MessageEnvelope;
import pt.ulusofona.cd.dto.ReservationPayload;
import pt.ulusofona.cd.model.Reservation;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReservationEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${reservation.events.reservation-created-events}")
    private String reservationCreatedEventsTopic;

    @Value("${reservation.events.reservation-confirmed-events}")
    private String reservationConfirmedEventsTopic;

    @Value("${reservation.events.reservation-cancelled-events}")
    private String reservationCancelledEventsTopic;

    public void sendReservationCreatedEvent(Reservation payload, String correlationId) {
        ReservationPayload event = ReservationPayload.createReservationPayload(payload);

        MessageEnvelope<ReservationPayload> envelope = new MessageEnvelope<>(
                UUID.randomUUID(),
                "ReservationCreated",
                "CREATED",
                Instant.now(),
                UUID.randomUUID(),
                correlationId,
                UUID.randomUUID().toString(),
                event   // payload
        );

        kafkaTemplate.send(reservationCreatedEventsTopic, payload.getId().toString(), envelope)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Sent reservation created event: " + event.getReservationId() + "]");
                    } else {
                        System.err.println("Unable to send message=[" + event + "] due to : " + ex.getMessage());
                    }
                });

    }

    public void sendReservationConfirmedEvent(Reservation payload, String correlationId) {
        ReservationPayload event = ReservationPayload.createReservationPayload(payload);

        MessageEnvelope<ReservationPayload> envelope = new MessageEnvelope<>(
                UUID.randomUUID(),
                "ReservationConfirmed",
                "CONFIRMED",
                Instant.now(),
                UUID.randomUUID(),
                correlationId,
                UUID.randomUUID().toString(),
                event   // payload
        );

        kafkaTemplate.send(reservationConfirmedEventsTopic, payload.getId().toString(), envelope)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Sent reservation confirmed event: " + event.getReservationId() + "]");
                    } else {
                        System.err.println("Unable to send message=[" + event + "] due to : " + ex.getMessage());
                    }
                });

    }

    public void sendReservationCancelledEvent(Reservation payload, String correlationId) {
        ReservationPayload event = ReservationPayload.createReservationPayload(payload);

        MessageEnvelope<ReservationPayload> envelope = new MessageEnvelope<>(
                UUID.randomUUID(),
                "ReservationCancelled",
                "CANCELLED",
                Instant.now(),
                UUID.randomUUID(),
                correlationId,
                UUID.randomUUID().toString(),
                event   // payload
        );

        kafkaTemplate.send(reservationCancelledEventsTopic, payload.getId().toString(), envelope)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Sent reservation cancelled event: " + event.getReservationId() + "]");
                    } else {
                        System.err.println("Unable to send message=[" + event + "] due to : " + ex.getMessage());
                    }
                });

    }
}
