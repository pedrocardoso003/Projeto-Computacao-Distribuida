package pt.ulusofona.cd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "pt.ulusofona.cd.client")
public class ReservationServiceA22308918Application {

    public static void main(String[] args) {
        SpringApplication.run(ReservationServiceA22308918Application.class, args);
    }

}
