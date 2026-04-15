package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.ReservationRequest;
import pt.ulusofona.cd.dto.ReservationResponse;
import pt.ulusofona.cd.model.Reservation;

import java.util.UUID;

public class ReservationMapper {

    public static Reservation toEntity(ReservationRequest dto) {
        Reservation r = new Reservation();
        r.setRestaurantId(UUID.fromString(dto.getRestaurantId()));
        //r.setAvailabilitySlotId(UUID.fromString(dto.getAvailabilitySlotId()));
        r.setCustomerName(dto.getCustomerName());
        r.setCustomerEmail(dto.getCustomerEmail());
        r.setPartySize(dto.getPartySize());
        r.setScheduledAt(dto.getScheduledAt());
        return r;
    }

    public static ReservationResponse toResponse(Reservation entity) {
        ReservationResponse r = new ReservationResponse();
        r.setId(entity.getId());
        r.setRestaurantId(entity.getRestaurantId());
        r.setAvailabilitySlotId(entity.getAvailabilitySlotId());
        r.setCustomerName(entity.getCustomerName());
        r.setCustomerEmail(entity.getCustomerEmail());
        r.setPartySize(entity.getPartySize());
        r.setStatus(entity.getStatus());
        return r;
    }
}