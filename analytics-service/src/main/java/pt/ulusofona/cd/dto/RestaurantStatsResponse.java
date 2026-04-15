package pt.ulusofona.cd.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class RestaurantStatsResponse {
    private UUID restaurantId;
    private String restaurantName;
    private int totalReservations;
    private Instant updatedAt;
}