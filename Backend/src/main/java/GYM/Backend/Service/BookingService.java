package GYM.Backend.Service;

import GYM.Backend.Entites.Booking;
import GYM.Backend.Entites.Classes;
import GYM.Backend.Entites.User;
import GYM.Backend.Exceptions.BookingNotFound;
import GYM.Backend.Exceptions.ClassNotFound;
import GYM.Backend.Repositories.BookingRepository;
import GYM.Backend.Repositories.ClassesRepository;
import GYM.Backend.Repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ClassesRepository classesRepository;
    private final UserService userService;

    public BookingService(BookingRepository bookingRepository, ClassesRepository classesRepository, UserService userService) {
        this.bookingRepository = bookingRepository;
        this.classesRepository = classesRepository;
        this.userService = userService;
    }
    @Transactional
    public Booking create_booking(Long class_id,long user_id){
        Classes new_class = classesRepository.findById(class_id) .orElseThrow(() -> new ClassNotFound("class not found"));
        User user = userService.findUserById(user_id);
        Booking booking = new Booking();
        booking.setClassBooked(new_class);
        booking.setUser(user);
        booking.setActive(true);
        return bookingRepository.save(booking);

    }
    @Transactional
    public Booking cancel_booking(Long user_id,Long class_id){
        Booking booking = bookingRepository.findByUserIdAndClassBookedId(user_id,class_id).orElseThrow(() -> new BookingNotFound("no booking found"));
        booking.setActive(false);
        return booking;

    }
    @Transactional(readOnly = true)
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }
}
