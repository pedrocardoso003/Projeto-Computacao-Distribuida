package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ReservationRequest {

    @NotBlank
    private String restaurantId;

    //@NotBlank
    //private String availabilitySlotId;

    @NotBlank
    @Size(max = 255)
    private String customerName;

    @NotBlank
    @Email
    @Size(max = 100)
    private String customerEmail;

    @Min(1)
    private int partySize;

    @NotNull(message = "A data e hora da reserva são obrigatórias")
    //Descomentar quando for entreguar o projeto
    //Comentei para poder testar
    @Future(message = "A data e hora da reserva devem ser no futuro")
    private Instant scheduledAt;
}