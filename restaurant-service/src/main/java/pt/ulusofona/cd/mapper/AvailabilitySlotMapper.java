package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.AvailabilitySlotResponse;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.model.Restaurant;

public class AvailabilitySlotMapper {

    public static AvailabilitySlot toEntity(AvailabilitySlotRequest dto, Restaurant restaurant) {
        AvailabilitySlot slot = new AvailabilitySlot();
        slot.setDate(dto.getDate());
        slot.setRestaurant(restaurant);
        slot.setStartTime(dto.getStartTime());
        slot.setEndTime(dto.getEndTime());
        slot.setCapacity(dto.getCapacity());
        slot.setSeatsAvailable(dto.getCapacity());
        return slot;
    }

    public static AvailabilitySlotResponse toResponse(AvailabilitySlot entity) {
        AvailabilitySlotResponse r = new AvailabilitySlotResponse();
        r.setId(entity.getId());
        r.setRestaurantId(entity.getRestaurant().getId());
        r.setDate(entity.getDate());
        r.setStartTime(entity.getStartTime());
        r.setEndTime(entity.getEndTime());
        r.setCapacity(entity.getCapacity());
        r.setSeatsAvailable(entity.getSeatsAvailable());
        return r;
    }
}