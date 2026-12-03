
package SindhanurHomesBackend.service;

import SindhanurHomesBackend.entity.Booking;
import SindhanurHomesBackend.repository.BookingRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public Optional<Booking> getBookingByIdAndUserId(Long id, Long userId) {
        return bookingRepository.findByIdAndUser_Id(id, userId);
    }

    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getBookingsByProperty(Long propertyId) {
        return bookingRepository.findByPropertyId(propertyId);
    }

    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    public List<Booking> getBookingsByUserAndStatus(Long userId, String status) {
        return bookingRepository.findByUser_IdAndStatus(userId, status);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    public boolean deleteBookingByUserId(Long id, Long userId) {
        Optional<Booking> booking = bookingRepository.findByIdAndUser_Id(id, userId);

        if (booking.isEmpty()) {
            return false;
        }

        bookingRepository.delete(booking.get());
        return true;
    }
}
