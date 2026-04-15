package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class MenuItemRequest {

    @NotBlank
    @Size(max = 255)
    private String name;

    private UUID restaurantId;

    @Size(max = 100)
    private String description;

    @NotNull
    private BigDecimal price;

    @Size(max = 10)
    private String currency;
}