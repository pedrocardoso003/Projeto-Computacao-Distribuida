package pt.ulusofona.cd.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;
import pt.ulusofona.cd.dto.MessageEnvelope;
import pt.ulusofona.cd.dto.NotificationRequest;
import pt.ulusofona.cd.dto.ReservationCancelled;
import pt.ulusofona.cd.dto.ReservationEventPayload;
import pt.ulusofona.cd.model.NotificationEventType;
import pt.ulusofona.cd.service.NotificationService;
import pt.ulusofona.cd.util.MessageEnvelopeConverter;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReservationEventConsumer {

    private final MessageEnvelopeConverter messageConverter;
    private final NotificationService notificationService;
    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 3000, multiplier = 2.0),
            dltTopicSuffix = ".DLT"
    )
    @KafkaListener(
            topics = "${reservation.events.reservation-created-events}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listenReservationCreatedEvent(String rawMessage) {
        try {
            log.info("Received CREATED event: {}", rawMessage);

            MessageEnvelope<ReservationEventPayload> message =
                    messageConverter.convertFromJson(rawMessage, ReservationEventPayload.class);

            ReservationEventPayload payload = message.getPayload();

            NotificationRequest request = NotificationRequest.builder()
                    .reservationId(UUID.fromString(payload.getReservationId()))
                    .restaurantId(UUID.fromString(payload.getRestaurantId()))
                    .recipient(payload.getCustomerEmail())
                    .eventType(NotificationEventType.RESERVATION_CREATED)
                    .message(String.format(
                            "Reservation created for %s. Party size: %d. Scheduled: %s",
                            payload.getCustomerName(),
                            payload.getPartySize(),
                            payload.getScheduledAt()
                    ))
                    .build();

            notificationService.createNotification(request, message.getTraceId());

            log.info("Processed CREATED event for reservation {}", payload.getReservationId());

            // Simulação de falha para testes
            if (payload.getReservationId().startsWith("FAIL")) {
                throw new RuntimeException("Simulated failure for " + payload.getReservationId());
            }
        } catch (Exception e) {
            log.error("Error processing Reservation Created Event", e);
            throw e;
        }
    }

    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 3000, multiplier = 2.0),
            dltTopicSuffix = ".DLT"
    )
    @KafkaListener(
            topics = "${reservation.events.reservation-confirmed-events}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listenReservationConfirmed(String rawMessage) {
        try {
            log.info("Received CONFIRMED event: {}", rawMessage);

            MessageEnvelope<ReservationEventPayload> message =
                    messageConverter.convertFromJson(rawMessage, ReservationEventPayload.class);

            ReservationEventPayload payload = message.getPayload();

            NotificationRequest request = NotificationRequest.builder()
                    .reservationId(UUID.fromString(payload.getReservationId()))
                    .restaurantId(UUID.fromString(payload.getRestaurantId()))
                    .recipient(payload.getCustomerEmail())
                    .eventType(NotificationEventType.RESERVATION_CONFIRMED)
                    .message(String.format(
                            "✓ Reservation CONFIRMED for %s. Party size: %d. Scheduled: %s",
                            payload.getCustomerName(),
                            payload.getPartySize(),
                            payload.getScheduledAt()
                    ))
                    .build();

            notificationService.createNotification(request, message.getTraceId());

            log.info("Processed CONFIRMED event for reservation {}", payload.getReservationId());
        } catch (Exception e) {
            log.error("Error processing Reservation Confirmed Event", e);
            throw e;
        }
    }

    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 3000, multiplier = 2.0),
            dltTopicSuffix = ".DLT"
    )
    @KafkaListener(
            topics = "${reservation.events.reservation-cancelled-events}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listenReservationCancelled(String rawMessage) {
        try {
            log.info("Received CANCELLED event: {}", rawMessage);

            MessageEnvelope<ReservationCancelled> message =
                    messageConverter.convertFromJson(rawMessage, ReservationCancelled.class);

            ReservationCancelled payload = message.getPayload();

            NotificationRequest request = NotificationRequest.builder()
                    .reservationId(UUID.fromString(payload.getReservationId()))
                    .restaurantId(UUID.fromString(payload.getRestaurantId()))
                    .recipient(payload.getCustomerEmail())
                    .eventType(NotificationEventType.RESERVATION_CANCELLED)
                    .message(String.format(
                            "✗ Reservation CANCELLED for %s.",
                            payload.getCustomerName()
                    ))
                    .build();

            notificationService.createNotification(request, message.getTraceId());

            log.info("Processed CANCELLED event for reservation {}", payload.getReservationId());
        }catch (Exception e) {
            log.error("Error processing Reservation Cancelled Event", e);
            throw e;
        }
    }
    @DltHandler
    public void handleDlt(String rawMessage) {
        try {
            log.error("Message moved to DLT: {}", rawMessage);

            try {
                MessageEnvelope<ReservationEventPayload> message =
                        messageConverter.convertFromJson(rawMessage, ReservationEventPayload.class);
                log.error("DLT - Reservation ID: {}", message.getPayload().getReservationId());
            } catch (Exception e) {
                log.error("Failed to parse DLT message payload", e);
            }

        } catch (Exception e) {
            log.error("Error handling DLT", e);
        }
    }
}