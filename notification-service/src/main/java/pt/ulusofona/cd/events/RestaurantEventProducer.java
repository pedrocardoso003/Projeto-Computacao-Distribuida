package pt.ulusofona.cd.events;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import pt.ulusofona.cd.dto.NotificationPayload;
import pt.ulusofona.cd.dto.RestaurantNotificationEvent;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RestaurantEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    @Value("${restaurant.events.restaurant-notified-events}")
    private String restaurantNotifiedTopic;

    public void sendRestaurantNotifiedEvent(
            UUID notificationId,
            UUID reservationId,
            String recipient,
            UUID traceId,
            String status
    ) {

        RestaurantNotificationEvent event =
                new RestaurantNotificationEvent(
                        "restaurant-notified",
                        status,
                        Instant.now(),
                        traceId,
                        new NotificationPayload(
                                notificationId.toString(),
                                reservationId.toString(),
                                recipient
                        )
                );

        kafkaTemplate
                .send(restaurantNotifiedTopic, reservationId.toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Sent restaurant-notified event: " + event);
                    } else {
                        System.err.println(
                                "Failed to send restaurant-notified event: "
                                        + ex.getMessage()
                        );
                    }
                });
    }
}
