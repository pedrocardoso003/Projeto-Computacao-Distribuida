package pt.ulusofona.cd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationCancelled {

    private String reservationId;
    private String restaurantId;
    private String customerEmail;
    private String customerName;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant cancelledAt;

}