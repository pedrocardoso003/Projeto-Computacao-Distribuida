package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import pt.ulusofona.cd.model.NotificationEventType;

import java.util.UUID;

@Getter
@Setter
@Builder
public class NotificationRequest {

    @NotBlank
    @Size(max = 255)
    private String name;

    private UUID reservationId;

    @NotNull
    private UUID restaurantId;  // (faltava) (achyo eu)=

    @Size(max = 500)
    private String message;

    @NotNull
    private NotificationEventType eventType;

    private String recipient;
}