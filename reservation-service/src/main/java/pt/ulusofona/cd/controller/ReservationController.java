package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.ReservationRequest;
import pt.ulusofona.cd.dto.ReservationResponse;
import pt.ulusofona.cd.mapper.ReservationMapper;
import pt.ulusofona.cd.model.Reservation;
import pt.ulusofona.cd.service.ReservationService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponse> createReservation(@Valid @RequestBody ReservationRequest reservation) {
        ReservationResponse created = reservationService.createReservation(reservation);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponse>> getAllReservations(
            @RequestParam(required = false) String country
    ) {

        List<Reservation> reservations;

        reservations = reservationService.getAllReservations();

        List<ReservationResponse> responseList = reservations.stream()
                .map(ReservationMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<ReservationResponse> confirmReservation(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
                reservationService.confirmReservation(id)
        );
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancelReservation(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
                reservationService.cancelReservation(id)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getReservationById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
                reservationService.getReservationById(id)
        );
    }

}
