package pt.ulusofona.cd.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class AvailabilityResultResponse {
    private String message;
    private List<AvailabilitySlotResponse> slots;
}
