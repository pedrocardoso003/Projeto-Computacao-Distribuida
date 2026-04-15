package pt.ulusofona.cd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantEventPayload {

    private String restaurantId;
    private String name;
    private String city;
    private String country;
    private int phone;
    private String email;

    //Não sei se é necessário fazer mais algum construtor
    //E talvez usar UUID em vez de String para os IDs
}