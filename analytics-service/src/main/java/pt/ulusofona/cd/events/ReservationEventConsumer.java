package pt.ulusofona.cd.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;
import pt.ulusofona.cd.client.RestaurantClient;
import pt.ulusofona.cd.dto.MessageEnvelope;
import pt.ulusofona.cd.dto.ReservationEventPayload;
import pt.ulusofona.cd.repository.AnalyticsRepository;
import pt.ulusofona.cd.service.AnalyticsService;
import pt.ulusofona.cd.util.MessageEnvelopeConverter;


@Slf4j
@Component
@RequiredArgsConstructor
public class ReservationEventConsumer {

    private final MessageEnvelopeConverter messageConverter;
    private final AnalyticsService analyticsService;
    private final AnalyticsRepository analyticsRepository;
    private final RestaurantClient restaurantClient;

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

            analyticsService.handleReservationCreated(payload);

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