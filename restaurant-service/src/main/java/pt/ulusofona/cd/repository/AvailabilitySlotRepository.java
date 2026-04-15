package pt.ulusofona.cd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.model.AvailabilitySlot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AvailabilitySlotRepository extends JpaRepository<AvailabilitySlot, UUID> {

    List<AvailabilitySlot> findByRestaurantId(UUID restaurantId);

    List<AvailabilitySlot> findByRestaurantIdAndDateAndSeatsAvailableGreaterThanEqual(
            UUID restaurantId,
            LocalDate date,
            int seatsAvailable
    );

    @Query("""
        SELECT COUNT(a) > 0 FROM AvailabilitySlot a
        WHERE a.restaurant.id = :restaurantId
        AND a.date = :date
        AND (
            (:start < a.endTime AND :end > a.startTime)
        )
    """)
    boolean existsOverlappingSlot(
            UUID restaurantId,
            LocalDate date,
            LocalTime start,
            LocalTime end
    );
}