package SindhanurHomesBackend.dto;

import java.time.LocalDateTime;

import SindhanurHomesBackend.entity.Booking;

public class BookingResponse {

    private Long id;
    private Long userId;
    private String userName;
    private String userEmail;
    private Long propertyId;
    private String propertyTitle;
    private LocalDateTime bookingDate;
    private LocalDateTime visitDate;
    private String status;
    private String message;

    public BookingResponse(Booking booking) {

        this.id = booking.getId();

        if (booking.getUser() != null) {
            this.userId = booking.getUser().getId();
            this.userName = booking.getUser().getName();
            this.userEmail = booking.getUser().getEmail();
        }

        if (booking.getProperty() != null) {
            this.propertyId = booking.getProperty().getId();
            this.propertyTitle = booking.getProperty().getTitle();
        }

        this.bookingDate = booking.getBookingDate();
        this.visitDate = booking.getVisitDate();
        this.status = booking.getStatus();
        this.message = booking.getMessage();
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public String getPropertyTitle() {
        return propertyTitle;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
