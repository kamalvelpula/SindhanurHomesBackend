
package SindhanurHomesBackend.controller;

import SindhanurHomesBackend.entity.Booking;
import SindhanurHomesBackend.entity.User;
import SindhanurHomesBackend.entity.Property;
import SindhanurHomesBackend.entity.Notification;
import SindhanurHomesBackend.dto.BookingResponse;
import SindhanurHomesBackend.repository.UserRepository;
import SindhanurHomesBackend.repository.PropertyRepository;
import SindhanurHomesBackend.service.BookingService;
import SindhanurHomesBackend.service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;
    private final NotificationService notificationService;

    public BookingController(
            BookingService bookingService,
            UserRepository userRepository,
            PropertyRepository propertyRepository,
            NotificationService notificationService) {

        this.bookingService = bookingService;
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
        this.notificationService = notificationService;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));
    }

    private Long getUserId(Authentication authentication) {
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("User not found"));

        return user.getId();
    }

    private BookingResponse toResponse(Booking booking) {
        return new BookingResponse(booking);
    }

    private List<BookingResponse> toResponseList(List<Booking> bookings) {
        return bookings.stream()
                .map(BookingResponse::new)
                .toList();
    }

    @PostMapping
    public ResponseEntity<?> createBooking(
            @RequestBody Booking booking,
            Authentication authentication) {

        if (booking.getProperty() == null ||
                booking.getProperty().getId() == null) {

            return ResponseEntity.badRequest()
                    .body("Property ID is required.");
        }

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("User not found"));

        Long propertyId = booking.getProperty().getId();

        Property property = propertyRepository.findById(propertyId)
                .orElse(null);

        if (property == null) {
            return ResponseEntity.badRequest()
                    .body("Property not found.");
        }

        booking.setUser(user);
        booking.setProperty(property);
        booking.setId(null);

        Booking savedBooking = bookingService.saveBooking(booking);

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setTitle("Booking Request Received");
        notification.setMessage(
                "Your site visit booking request has been submitted successfully.");

        notificationService.saveNotification(notification);

        return ResponseEntity.ok(toResponse(savedBooking));
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> getAllBookings(
            Authentication authentication) {

        List<Booking> bookings;

        if (isAdmin(authentication)) {
            bookings = bookingService.getAllBookings();
        } else {
            bookings = bookingService.getBookingsByUser(
                    getUserId(authentication));
        }

        return ResponseEntity.ok(toResponseList(bookings));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookingById(
            @PathVariable Long id,
            Authentication authentication) {

        if (isAdmin(authentication)) {
            return bookingService.getBookingById(id)
                    .map(this::toResponse)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        return bookingService.getBookingByIdAndUserId(
                id, getUserId(authentication))
                .map(this::toResponse)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getBookingsByUser(
            @PathVariable Long userId,
            Authentication authentication) {

        if (!isAdmin(authentication) &&
                !getUserId(authentication).equals(userId)) {

            return ResponseEntity.status(403).body("Access denied.");
        }

        return ResponseEntity.ok(
                toResponseList(bookingService.getBookingsByUser(userId)));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<?> getBookingsByProperty(
            @PathVariable Long propertyId,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.status(403)
                    .body("Admin access required.");
        }

        return ResponseEntity.ok(
                toResponseList(
                        bookingService.getBookingsByProperty(propertyId)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getBookingsByStatus(
            @PathVariable String status,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.status(403)
                    .body("Admin access required.");
        }

        return ResponseEntity.ok(
                toResponseList(bookingService.getBookingsByStatus(status)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBooking(
            @PathVariable Long id,
            Authentication authentication) {

        if (isAdmin(authentication)) {
            if (bookingService.getBookingById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            bookingService.deleteBooking(id);
            return ResponseEntity.noContent().build();
        }

        boolean deleted = bookingService.deleteBookingByUserId(
                id, getUserId(authentication));

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
