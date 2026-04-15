package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.RestaurantRequest;
import pt.ulusofona.cd.dto.RestaurantResponse;
import pt.ulusofona.cd.model.Restaurant;

public class RestaurantMapper {

    public static Restaurant toEntity(RestaurantRequest dto) {
        Restaurant r = new Restaurant();
        r.setName(dto.getName());
        r.setCity(dto.getCity());
        r.setCountry(dto.getCountry());
        r.setPhone(dto.getPhone());
        r.setEmail(dto.getEmail());
        return r;
    }

    public static RestaurantResponse toResponse(Restaurant entity) {
        RestaurantResponse r = new RestaurantResponse();
        r.setId(entity.getId());
        r.setName(entity.getName());
        r.setCity(entity.getCity());
        r.setCountry(entity.getCountry());
        r.setPhone(entity.getPhone());
        return r;
    }
}