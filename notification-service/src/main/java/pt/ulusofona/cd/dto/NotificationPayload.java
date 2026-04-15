package pt.ulusofona.cd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationPayload {

    private String notificationId;
    private String reservationId;
    private String recipient;
}
