package pt.ulusofona.cd.dto;

import lombok.Getter;
import lombok.Setter;
import pt.ulusofona.cd.model.ReservationStatus;

import java.util.UUID;

@Getter
@Setter
public class ReservationResponse {
    private UUID id;
    private UUID restaurantId;
    private UUID availabilitySlotId;
    private String customerName;
    private String customerEmail;
    private int partySize;
    private ReservationStatus status;
}