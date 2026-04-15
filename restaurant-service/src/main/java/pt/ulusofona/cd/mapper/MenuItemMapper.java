package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.MenuItemRequest;
import pt.ulusofona.cd.dto.MenuItemResponse;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.service.RestaurantService;

public class MenuItemMapper {

    public static MenuItem toEntity(MenuItemRequest dto, Restaurant restaurant) {
        MenuItem m = new MenuItem();
        m.setName(dto.getName());
        m.setRestaurant(restaurant);
        m.setDescription(dto.getDescription());
        m.setPrice(dto.getPrice());
        m.setCurrency(dto.getCurrency());
        return m;
    }

    public static MenuItemResponse toResponse(MenuItem entity) {
        MenuItemResponse r = new MenuItemResponse();
        r.setId(entity.getId());
        r.setRestaurantId(entity.getRestaurant().getId());
        r.setName(entity.getName());
        r.setDescription(entity.getDescription());
        r.setPrice(entity.getPrice());
        r.setCurrency(entity.getCurrency());
        return r;
    }
}