package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.RestaurantStatsResponse;
import pt.ulusofona.cd.model.RestaurantStats;

public class AnalyticsMapper {

    //to entity not needed

    public static RestaurantStatsResponse toResponse(RestaurantStats entity) {
        RestaurantStatsResponse r = new RestaurantStatsResponse();
        r.setRestaurantId(entity.getRestaurantId());
        r.setRestaurantName(entity.getRestaurantName());
        r.setTotalReservations(entity.getTotalReservations());
        r.setUpdatedAt(entity.getUpdatedAt());
        return r;
    }
}