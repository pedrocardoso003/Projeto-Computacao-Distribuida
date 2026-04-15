package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.NotificationRequest;
import pt.ulusofona.cd.dto.NotificationResponse;
import pt.ulusofona.cd.model.Notification;
import pt.ulusofona.cd.model.NotificationStatus;

import java.time.Instant;

public class NotificationMapper {

    public static Notification toEntity(NotificationRequest dto) {
        Notification notification = new Notification();
        notification.setReservationId(dto.getReservationId());
        notification.setEventType(dto.getEventType());
        notification.setRecipient(dto.getRecipient());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setSentAt(Instant.now());
        return notification;
    }

    public static NotificationResponse toResponse(Notification entity) {
        NotificationResponse r = new NotificationResponse();
        r.setId(entity.getId());
        r.setReservationId(entity.getReservationId());
        r.setEventType(String.valueOf(entity.getEventType()));
        r.setRecipient(entity.getRecipient());
        r.setStatus(entity.getStatus().name());
        r.setSentAt(entity.getSentAt());
        return r;
    }
}