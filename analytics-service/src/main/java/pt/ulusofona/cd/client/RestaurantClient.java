package pt.ulusofona.cd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pt.ulusofona.cd.dto.RestaurantClientResponse;

import java.util.UUID;

@FeignClient(name = "restaurant-service", url = "http://restaurant-service:8082", path = "/api/v1/restaurants")
public interface RestaurantClient {

    @GetMapping("/{id}")
    RestaurantClientResponse getRestaurantById(@PathVariable("id") UUID id);

}
