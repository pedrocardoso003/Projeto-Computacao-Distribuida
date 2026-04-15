package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.RestaurantRequest;
import pt.ulusofona.cd.exception.RestaurantNotFoundException;
import pt.ulusofona.cd.mapper.RestaurantMapper;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    @Transactional
    public Restaurant createRestaurant(RestaurantRequest request) {
        Restaurant restaurant = RestaurantMapper.toEntity(request);

        return restaurantRepository.save(restaurant);
    }

    @Transactional(readOnly = true)
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant getRestaurantById(UUID id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException("Restaurant not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Restaurant> getRestaurantsByCountry(String country) {
        return restaurantRepository.findByCountry(country);
    }

    @Transactional
    public Restaurant updateRestaurant(UUID id, RestaurantRequest restaurantDetails) {
        Restaurant restaurant = RestaurantMapper.toEntity(restaurantDetails);
        return restaurantRepository.save(restaurant);
    }

    @Transactional
    public void deleteRestaurant(UUID id) {
        Restaurant restaurant = getRestaurantById(id);

        restaurantRepository.delete(restaurant);
    }

}
