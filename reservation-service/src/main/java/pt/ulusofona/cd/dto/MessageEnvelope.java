package pt.ulusofona.cd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageEnvelope<T> {
    private UUID messageId;
    private String eventType;
    private String status;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant occurredAt;
    private UUID traceId;
    private String correlationId;
    private String causationId;
    private T payload;
}
