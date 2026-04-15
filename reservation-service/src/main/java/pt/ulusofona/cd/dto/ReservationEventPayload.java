package pt.ulusofona.cd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationEventPayload {

    private String reservationId;
    private String restaurantId;
    private String customerName;
    private String customerEmail;
    private int partySize;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant scheduledAt;

    //Não sei se é necessário fazer mais algum construtor
    //E talvez usar UUID em vez de String para os IDs

    //construtor para reservation cancelled

}