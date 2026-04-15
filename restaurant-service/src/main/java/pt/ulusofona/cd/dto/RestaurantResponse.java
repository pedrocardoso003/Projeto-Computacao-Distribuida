package pt.ulusofona.cd.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class RestaurantResponse {
    private UUID id;
    private String name;
    private String city;
    private String country;
    private String phone;
}