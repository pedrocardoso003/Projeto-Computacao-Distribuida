package pt.ulusofona.cd.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "restaurant_stats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantStats {

    @Id
    @Column(name = "restaurant_id", nullable = false)
    private UUID restaurantId;

    @Size(max = 255)
    @Column(name = "restaurant_name", length = 255)
    private String restaurantName;

    @Column(name = "total_reservations", nullable = false)
    private int totalReservations;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

}