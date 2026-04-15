package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.client.RestaurantClient;
import pt.ulusofona.cd.dto.AvailabilityResultResponse;
import pt.ulusofona.cd.dto.AvailabilitySlotResponse;
import pt.ulusofona.cd.dto.ReservationRequest;
import pt.ulusofona.cd.dto.ReservationResponse;
import pt.ulusofona.cd.events.ReservationEventProducer;
import pt.ulusofona.cd.exception.ReservationNotFoundException;
import pt.ulusofona.cd.mapper.ReservationMapper;
import pt.ulusofona.cd.model.Reservation;
import pt.ulusofona.cd.model.ReservationStatus;
import pt.ulusofona.cd.repository.ReservationRepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RestaurantClient restaurantClient;
    private final ReservationEventProducer reservationEventProducer;

    @Transactional
    public ReservationResponse createReservation(ReservationRequest request) {

        Instant scheduledAt = request.getScheduledAt();
        LocalDate date = scheduledAt.atZone(ZoneId.of("UTC")).toLocalDate();
        LocalTime time = scheduledAt.atZone(ZoneId.of("UTC")).toLocalTime();

        AvailabilityResultResponse availability =
                restaurantClient.getAvailability(
                        UUID.fromString(request.getRestaurantId()),
                        date,
                        request.getPartySize()
                );

        if (availability == null || availability.getSlots().isEmpty()) {
            throw new IllegalStateException("No availability for the selected date");
        }

        AvailabilitySlotResponse selectedSlot = availability.getSlots().stream()
                .filter(slot ->
                        !slot.getStartTime().isAfter(time) &&
                                slot.getEndTime().isAfter(time)
                )
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("No availability for the selected time"));

        Reservation reservation = ReservationMapper.toEntity(request);
        reservation.setAvailabilitySlotId(selectedSlot.getId());
        reservation.setStatus(ReservationStatus.PENDING);

        Reservation saved = reservationRepository.save(reservation);

        reservationEventProducer.sendReservationCreatedEvent(reservation, UUID.randomUUID().toString());

        return ReservationMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ReservationResponse getReservationById(UUID reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() ->
                        new RuntimeException("Reservation not found with id: " + reservationId));

        return ReservationMapper.toResponse(reservation);
    }

    @Transactional
    public ReservationResponse confirmReservation(UUID reservationId) {

        Reservation reservation = getReservationOrThrow(reservationId);

        if (reservation.getStatus() != ReservationStatus.PENDING) {
            throw new IllegalStateException("Only PENDING reservations can be confirmed");
        }

        AvailabilitySlotResponse selectedSlot = restaurantClient.getAvailability(reservation.getRestaurantId(),
                reservation.getScheduledAt().atZone(ZoneId.of("UTC")).toLocalDate(),
                reservation.getPartySize()
        ).getSlots().stream()
                .filter(slot -> slot.getId().equals(reservation.getAvailabilitySlotId()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("No availability slot found for the reservation"));

        restaurantClient.reserveSeats(
                UUID.fromString(String.valueOf(reservation.getRestaurantId())),
                selectedSlot.getId(),
                reservation.getPartySize()
        );

        reservation.setStatus(ReservationStatus.CONFIRMED);

        Reservation saved = reservationRepository.save(reservation);

        reservationEventProducer.sendReservationConfirmedEvent(reservation, UUID.randomUUID().toString());

        return ReservationMapper.toResponse(saved);
    }

    @Transactional
    public ReservationResponse cancelReservation(UUID reservationId) {

        Reservation reservation = getReservationOrThrow(reservationId);

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new IllegalStateException("Reservation already cancelled");
        }

        if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
            try {
                restaurantClient.releaseSeats(
                        reservation.getRestaurantId(),
                        reservation.getAvailabilitySlotId(),
                        reservation.getPartySize()
                );
            } catch (Exception e) {
                throw new IllegalStateException("Failed to release seats for confirmed reservation");
            }
        }

        reservation.setStatus(ReservationStatus.CANCELLED);

        Reservation saved = reservationRepository.save(reservation);

        reservationEventProducer.sendReservationCancelledEvent(reservation, UUID.randomUUID().toString());

        return ReservationMapper.toResponse(saved);
    }


    //validations
    private Reservation getReservationOrThrow(UUID id) {
        return reservationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Reservation not found with id: " + id));
    }

}
