package pt.ulusofona.cd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pt.ulusofona.cd.model.Reservation;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationPayload {
    private String reservationId;
    private String restaurantId;
    private String customerName;
    private String customerEmail;
    private int partySize;
    LocalDate scheduledDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant updatedAt;

    public static ReservationPayload createReservationPayload(Reservation reservation) {
        return ReservationPayload.builder()
                .reservationId(String.valueOf(reservation.getId()))
                .restaurantId(String.valueOf(reservation.getRestaurantId()))
                .customerName(reservation.getCustomerName())
                .customerEmail(reservation.getCustomerEmail())
                .partySize(reservation.getPartySize())
                .scheduledDate(reservation.getScheduledAt().atZone(ZoneId.of("UTC")).toLocalDate())
                .updatedAt(reservation.getUpdatedAt())
                .build();
    }

}