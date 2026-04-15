package pt.ulusofona.cd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pt.ulusofona.cd.model.Notification;
import pt.ulusofona.cd.model.NotificationEventType;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationEvent {

    private String eventType;
    private String reservationId;
    private String restaurantEmail;
    private String customerEmail;
    private UUID traceId;
    private Instant occurredAt;

    public Notification toNotificationRequest() {
        Notification notification = new Notification();
        notification.setReservationId(UUID.fromString(this.reservationId));
        notification.setRestaurantEmail(this.restaurantEmail);
        notification.setCustomerEmail(this.customerEmail);
        notification.setEventType(NotificationEventType.valueOf(this.eventType));
        notification.setOccurredAt(this.occurredAt);
        return notification;
    }
}
