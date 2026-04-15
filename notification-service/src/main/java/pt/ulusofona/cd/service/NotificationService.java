package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.NotificationRequest;
import pt.ulusofona.cd.dto.ReservationEvent;
import pt.ulusofona.cd.mapper.NotificationMapper;
import pt.ulusofona.cd.model.Notification;
import pt.ulusofona.cd.model.NotificationEventType;
import pt.ulusofona.cd.model.NotificationStatus;
import pt.ulusofona.cd.model.ProcessedEvent;
import pt.ulusofona.cd.repository.NotificationRepository;
import pt.ulusofona.cd.events.RestaurantEventProducer;
import pt.ulusofona.cd.repository.ProcessedEventRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final ProcessedEventRepository processedEventRepository;
    private final RestaurantEventProducer restaurantEventProducer;


    @Transactional
    public Notification createNotification(NotificationRequest request,UUID traceId) {

        try {
            processedEventRepository.save(
                    new ProcessedEvent(traceId, request.getEventType(), Instant.now())
            );
        } catch (DataIntegrityViolationException e) {
            // evento já foi processado
            return null;
        }

        Notification notification = NotificationMapper.toEntity(request);
        notification.setStatus(NotificationStatus.SENT);
        notification.setOccurredAt(Instant.now());

        Notification saved = notificationRepository.save(notification);

        restaurantEventProducer.sendRestaurantNotifiedEvent(
                saved.getId(),
                saved.getReservationId(),
                saved.getRecipient(),
                traceId,
                saved.getStatus().name()
        );

        processedEventRepository.save(
                new ProcessedEvent(
                        traceId,
                        request.getEventType(),
                        Instant.now()
                )
        );

        return saved;
    }

    public List<Notification> getNotifications(UUID reservationId) {
        return notificationRepository.findByReservationId(reservationId);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

}
