package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.MenuItemRequest;
import pt.ulusofona.cd.dto.MenuItemResponse;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.service.MenuItemService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping("/restaurants/{restaurantId}/menu-items")
    public ResponseEntity<MenuItemResponse> addMenuItem( @PathVariable UUID restaurantId,
            @Valid @RequestBody MenuItemRequest request
    ) {
        MenuItemResponse response =
                menuItemService.addMenuItem(restaurantId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/restaurants/{restaurantId}/menu-items")
    public ResponseEntity<List<MenuItemResponse>> getMenuByRestaurant(
            @PathVariable UUID restaurantId
    ) {
        return ResponseEntity.ok(
                menuItemService.getMenuByRestaurant(restaurantId)
        );
    }
    @GetMapping("/restaurants/menu-items")
    public ResponseEntity<List<MenuItemResponse>> getAllMenuItems() {
        return ResponseEntity.ok(
                menuItemService.getAllMenuItems()
        );
    }

    @PutMapping("/menu-items/{menuItemId}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(
            @PathVariable UUID menuItemId,
            @Valid @RequestBody MenuItemRequest request
    ) {
        return ResponseEntity.ok(
                menuItemService.updateMenuItem(menuItemId, request)
        );
    }

    @DeleteMapping("/menu-items/{menuItemId}")
    public ResponseEntity<Void> deleteMenuItem(
            @PathVariable UUID menuItemId
    ) {
        menuItemService.deleteMenuItem(menuItemId);
        return ResponseEntity.noContent().build();
    }

}
