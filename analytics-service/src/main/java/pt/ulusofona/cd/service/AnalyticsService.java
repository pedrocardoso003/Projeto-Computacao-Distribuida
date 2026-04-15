package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.client.RestaurantClient;
import pt.ulusofona.cd.dto.ReservationEventPayload;
import pt.ulusofona.cd.dto.RestaurantClientResponse;
import pt.ulusofona.cd.dto.RestaurantStatsResponse;
import pt.ulusofona.cd.exception.AnalyticsNotFoundException;
import pt.ulusofona.cd.mapper.AnalyticsMapper;
import pt.ulusofona.cd.model.RestaurantStats;
import pt.ulusofona.cd.repository.AnalyticsRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AnalyticsRepository analyticsRepository;
    private final RestaurantClient restaurantClient;

    @Transactional
    public List<RestaurantStats> getTopRestaurants() {
        return analyticsRepository.findAll(Sort.by(Sort.Direction.DESC, "totalReservations"));
    }

    @Transactional
    public void handleReservationCreated(ReservationEventPayload payload) {

        UUID restaurantId = UUID.fromString(payload.getRestaurantId());

        RestaurantStats stats = analyticsRepository.findById(restaurantId)
                .orElseGet(() -> createInitialStats(restaurantId));

        stats.setTotalReservations(stats.getTotalReservations() + 1);
        stats.setUpdatedAt(Instant.now());

        analyticsRepository.save(stats);
    }

    private RestaurantStats createInitialStats(UUID restaurantId) {
        RestaurantClientResponse r =
                restaurantClient.getRestaurantById(restaurantId);

        RestaurantStats stats = new RestaurantStats();
        stats.setRestaurantId(restaurantId);
        stats.setRestaurantName(r.getName());
        stats.setTotalReservations(0);
        stats.setUpdatedAt(Instant.now());
        return stats;
    }


}
