package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.AvailabilitySlotResponse;
import pt.ulusofona.cd.exception.RestaurantNotFoundException;
import pt.ulusofona.cd.mapper.AvailabilitySlotMapper;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.repository.AvailabilitySlotRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AvailabilitySlotService {

    private final AvailabilitySlotRepository availabilitySlotRepository;
    private final RestaurantRepository restaurantRepository;

    @Transactional
    public AvailabilitySlotResponse createSlot(UUID restaurantId, AvailabilitySlotRequest request) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new RestaurantNotFoundException("Restaurant not found with id: " + restaurantId));

        validateTimeRange(request);
        validateOverlappingSlots(restaurantId, request);

        AvailabilitySlot slot = AvailabilitySlotMapper.toEntity(request, restaurant);

        AvailabilitySlot saved = availabilitySlotRepository.save(slot);
        return AvailabilitySlotMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<AvailabilitySlotResponse> getSlotsByRestaurant(UUID restaurantId) {
        return availabilitySlotRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AvailabilitySlotResponse getSlotById(UUID slotId) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found with id: " + slotId));
        return AvailabilitySlotMapper.toResponse(slot);
    }

    @Transactional
    public List<AvailabilitySlotResponse> getAllAvailabilitySlots() {
        return availabilitySlotRepository.findAll()
                .stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AvailabilitySlotResponse> getSlotsByRestaurantAndDate(
            UUID restaurantId, LocalDate date, int partySize
    ) {
        return availabilitySlotRepository
                .findByRestaurantIdAndDateAndSeatsAvailableGreaterThanEqual(restaurantId, date, partySize)
                .stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();
    }

    @Transactional
    public AvailabilitySlotResponse updateSlot(
            UUID slotId, AvailabilitySlotRequest request
    ) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found with id: " + slotId));

        validateTimeRange(request);

        slot.setDate(request.getDate());
        slot.setStartTime(request.getStartTime());
        slot.setEndTime(request.getEndTime());

        if (request.getCapacity() < slot.getCapacity()) {
            int diff = slot.getCapacity() - request.getCapacity();
            slot.setSeatsAvailable(Math.max(0, slot.getSeatsAvailable() - diff));
        }

        slot.setCapacity(request.getCapacity());

        AvailabilitySlot updated = availabilitySlotRepository.save(slot);
        return AvailabilitySlotMapper.toResponse(updated);
    }

    @Transactional
    public void reserveSeats(UUID slotId, int seats) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found"));

        if (slot.getSeatsAvailable() < seats) {
            throw new IllegalStateException("Not enough available seats");
        }

        slot.setSeatsAvailable(slot.getSeatsAvailable() - seats);
    }

    @Transactional
    public void releaseSeats(UUID slotId, int seats) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found"));

        int newSeats = slot.getSeatsAvailable() + seats;

        if (newSeats > slot.getCapacity()) {
            newSeats = slot.getCapacity();
        }

        slot.setSeatsAvailable(newSeats);
    }

    @Transactional
    public void increaseAvailableSeats(UUID slotId, int seats) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found"));

        slot.setSeatsAvailable(
                Math.min(slot.getCapacity(), slot.getSeatsAvailable() + seats)
        );
    }

    @Transactional
    public void deleteSlot(UUID slotId) {
        AvailabilitySlot slot = availabilitySlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Availability slot not found with id: " + slotId));
        availabilitySlotRepository.delete(slot);
    }

    // Validation Methods
    private void validateTimeRange(AvailabilitySlotRequest request) {
        if (!request.getStartTime().isBefore(request.getEndTime())) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
    }

    private void validateOverlappingSlots(UUID restaurantId, AvailabilitySlotRequest request) {
        boolean overlaps = availabilitySlotRepository
                .existsOverlappingSlot(
                        restaurantId,
                        request.getDate(),
                        request.getStartTime(),
                        request.getEndTime()
                );

        if (overlaps) {
            throw new IllegalStateException("Overlapping availability slot");
        }
    }


}
