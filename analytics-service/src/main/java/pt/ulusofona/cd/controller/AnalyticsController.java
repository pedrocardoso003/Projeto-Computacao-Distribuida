package pt.ulusofona.cd.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.RestaurantStatsResponse;
import pt.ulusofona.cd.mapper.AnalyticsMapper;
import pt.ulusofona.cd.model.RestaurantStats;
import pt.ulusofona.cd.service.AnalyticsService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/top-restaurants")
    public ResponseEntity<List<RestaurantStatsResponse>> getTopRestaurants() {

        List<RestaurantStats> TopRestaurants;

        TopRestaurants = analyticsService.getTopRestaurants();

        List<RestaurantStatsResponse> responseList = TopRestaurants.stream()
                .map(AnalyticsMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

}
