package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.MenuItemRequest;
import pt.ulusofona.cd.dto.MenuItemResponse;
import pt.ulusofona.cd.dto.RestaurantRequest;
import pt.ulusofona.cd.exception.RestaurantNotFoundException;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.mapper.RestaurantMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.repository.MenuItemRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    @Transactional
    public MenuItemResponse addMenuItem(UUID restaurantId, MenuItemRequest request) {
        if (request.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        MenuItem menuItem = MenuItemMapper.toEntity(request,
                restaurantRepository.findById(restaurantId)
                        .orElseThrow(() -> new RestaurantNotFoundException("Restaurant not found with id: " + restaurantId))
        );

        MenuItem savedItem = menuItemRepository.save(menuItem);

        return MenuItemMapper.toResponse(savedItem);
    }

    @Transactional
    public MenuItemResponse updateMenuItem(UUID menuItemId, MenuItemRequest request) {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + menuItemId));

        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setCurrency(request.getCurrency());

        MenuItem updatedItem = menuItemRepository.save(menuItem);
        return MenuItemMapper.toResponse(updatedItem);
    }

    @Transactional
    public void deleteMenuItem(UUID menuItemId) {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + menuItemId));

        menuItemRepository.delete(menuItem);
    }

    @Transactional(readOnly = true)
    public List<MenuItemResponse> getMenuByRestaurant(UUID restaurantId) {
        List<MenuItem> menuItems = menuItemRepository.findByRestaurantId(restaurantId);
        return menuItems.stream()
                .map(MenuItemMapper::toResponse)
                .toList();
    }

    @Transactional
    public List<MenuItemResponse> getAllMenuItems() {
        List<MenuItem> menuItems = menuItemRepository.findAll();
        return menuItems.stream()
                .map(MenuItemMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MenuItemResponse getMenuItemById(UUID menuItemId) {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + menuItemId));

        return MenuItemMapper.toResponse(menuItem);
    }

}
