package pt.ulusofona.cd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.model.Notification;
import pt.ulusofona.cd.model.NotificationEventType;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    List<Notification>findByReservationId(UUID restaurantId);
    boolean existsByReservationIdAndEventType(UUID reservationId, NotificationEventType eventType);
}