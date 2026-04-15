package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.NotificationRequest;
import pt.ulusofona.cd.dto.NotificationResponse;
import pt.ulusofona.cd.mapper.NotificationMapper;
import pt.ulusofona.cd.model.Notification;
import pt.ulusofona.cd.service.NotificationService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody NotificationRequest notification,
            @RequestHeader(value = "X-Trace-Id", required = false) String traceId) {

        // Se não houver traceId no header, cria um novo
        if (traceId == null || traceId.isEmpty()) {
            traceId = UUID.randomUUID().toString();
        }

        Notification created = notificationService.createNotification(notification, UUID.fromString(traceId));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(NotificationMapper.toResponse(created));
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<List<NotificationResponse>> getNotificationsByReservationId(@PathVariable UUID reservationId) {
        List<Notification> notifications = notificationService.getNotifications(reservationId);

        List<NotificationResponse> responseList = notifications.stream()
                .map(NotificationMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/all")
    public ResponseEntity<List<NotificationResponse>> getAllNotifications() {
        List<Notification> notifications = notificationService.getAllNotifications();
        List<NotificationResponse> responseList = notifications.stream()
                .map(NotificationMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responseList);
    }

}
