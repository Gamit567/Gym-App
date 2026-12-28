package GYM.Backend.Repositories;

import GYM.Backend.Entites.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByUserIdAndClassBookedId(Long userId, Long classId);

}