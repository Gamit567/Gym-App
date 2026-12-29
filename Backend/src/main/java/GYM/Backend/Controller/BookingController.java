package GYM.Backend.Controller;

import GYM.Backend.Entites.Booking;
import GYM.Backend.Entites.Classes;
import GYM.Backend.Service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService bookingService;
    public record CreateBookingRequest(Long user_id,Long class_id) {}
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<Booking>> findAll() {
        List<Booking> bookings = bookingService.findAll().stream()
                .toList();
        return ResponseEntity.ok(bookings);
    }

    @PostMapping("/create")
    public ResponseEntity<Booking> create(@RequestBody BookingController.CreateBookingRequest request) {
        var created = bookingService.create_booking(request.class_id(),request.user_id());
        return ResponseEntity.status(HttpStatus.CREATED).body((created));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancel(@PathVariable long user_id,@PathVariable long class_id) {
        return ResponseEntity.ok(bookingService.cancel_booking( class_id,user_id));
    }
}
