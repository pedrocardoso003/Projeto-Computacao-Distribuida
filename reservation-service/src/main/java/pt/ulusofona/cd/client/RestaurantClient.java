package pt.ulusofona.cd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pt.ulusofona.cd.dto.AvailabilityResultResponse;

import java.time.LocalDate;
import java.util.UUID;

@FeignClient(name = "restaurant-service", url = "http://restaurant-service:8082", path = "/api/v1/restaurants")
public interface RestaurantClient {

    @GetMapping("/{restaurantId}/availability")
    AvailabilityResultResponse getAvailability( @PathVariable("restaurantId") UUID restaurantId,
                                                @RequestParam("date") LocalDate date,
                                                @RequestParam("partySize") int partySize
    );

    @PostMapping("{restaurantId}/availability-slots/{slotId}/release")
    Void releaseSeats(@PathVariable("restaurantId") UUID restaurantId,
                      @PathVariable("slotId") UUID slotId,
                      @RequestParam("seats") int seats
    );

    @PostMapping("{restaurantId}/availability-slots/{slotId}/reserve")
    Void reserveSeats(@PathVariable("restaurantId") UUID restaurantId,
                      @PathVariable("slotId") UUID slotId,
                      @RequestParam("seats") int seats
    );
}
