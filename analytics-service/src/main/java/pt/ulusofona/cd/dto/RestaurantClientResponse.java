package pt.ulusofona.cd.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RestaurantClientResponse {
    private UUID id;
    private String name;
    private String city;
    private String country;
}