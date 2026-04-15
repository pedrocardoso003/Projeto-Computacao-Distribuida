package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.AvailabilityResultResponse;
import pt.ulusofona.cd.dto.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.AvailabilitySlotResponse;
import pt.ulusofona.cd.service.AvailabilitySlotService;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class AvailabilitySlotController {

    private final AvailabilitySlotService availabilitySlotService;

    @PostMapping("/restaurants/{restaurantId}/availability-slots")
    public ResponseEntity<AvailabilitySlotResponse> createSlot(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        AvailabilitySlotResponse response =
                availabilitySlotService.createSlot(restaurantId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/restaurants/{restaurantId}/availability-slots")
    public ResponseEntity<List<AvailabilitySlotResponse>> getSlotsByRestaurant(
            @PathVariable UUID restaurantId
    ) {
        return ResponseEntity.ok(
                availabilitySlotService.getSlotsByRestaurant(restaurantId)
        );
    }

    @GetMapping("/availability-slots/{slotId}")
    public ResponseEntity<AvailabilitySlotResponse> getSlotById(
            @PathVariable UUID slotId
    ) {
        return ResponseEntity.ok(
                availabilitySlotService.getSlotById(slotId)
        );
    }

    @GetMapping("/availability-slots/availability-slots")
    public ResponseEntity<List<AvailabilitySlotResponse>> getAllAvailabilitySlots() {
        return ResponseEntity.ok(
                availabilitySlotService.getAllAvailabilitySlots()
        );
    }

    @GetMapping("/restaurants/{restaurantId}/availability")
    public ResponseEntity<AvailabilityResultResponse> getAvailability(
            @PathVariable UUID restaurantId,
            @RequestParam LocalDate date,
            @RequestParam int partySize
    ) {
        List<AvailabilitySlotResponse> slots =
                availabilitySlotService.getSlotsByRestaurantAndDate(restaurantId, date, partySize);

        if (slots.isEmpty()) {
            return ResponseEntity.ok(
                    new AvailabilityResultResponse(
                            "No availability slots found for the selected date and party size",
                            List.of()
                    )
            );
        }

        return ResponseEntity.ok(
                new AvailabilityResultResponse(
                        "Available slots found",
                        slots
                )
        );
    }

    @PutMapping("/availability-slots/{availabilitySlotId}")
    public ResponseEntity<AvailabilitySlotResponse> updateAvailabilitySlot(
            @PathVariable UUID availabilitySlotId,
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        return ResponseEntity.ok(
                availabilitySlotService.updateSlot(availabilitySlotId, request)
        );
    }

    @PostMapping("/restaurants/{restaurantId}/availability-slots/{slotId}/reserve")
    public ResponseEntity<Void> reserveSeats(
            @PathVariable UUID restaurantId,
            @PathVariable UUID slotId,
            @RequestParam int seats
    ) {
        try {
            availabilitySlotService.reserveSeats(slotId, seats);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }

    @PostMapping("/restaurants/{restaurantId}/availability-slots/{slotId}/release")
    public ResponseEntity<Void> releaseSeats(
            @PathVariable UUID restaurantId,
            @PathVariable UUID slotId,
            @RequestParam int seats
    ) {
        try {
            availabilitySlotService.releaseSeats(slotId, seats);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);  // Caso o slot não seja encontrado
        }
    }

    @DeleteMapping("/availability-slots/{availabilitySlotId}")
    public ResponseEntity<Void> deleteAvailabilitySlot(
            @PathVariable UUID availabilitySlotId
    ) {
        availabilitySlotService.deleteSlot(availabilitySlotId);
        return ResponseEntity.noContent().build();
    }

}
