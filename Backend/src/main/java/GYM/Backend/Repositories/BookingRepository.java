package GYM.Backend.Repositories;

import GYM.Backend.Entites.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {
}
