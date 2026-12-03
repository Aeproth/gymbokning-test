package com.gymbooking.service;

import com.gymbooking.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {
    private AppClock clock;
    private BookingService bookingService;
    private GymClass yoga;
    private Member anna;


    @BeforeEach
    void setUp() {
        clock = new AppClock(LocalDateTime.of(2026, 11, 19, 9, 0));
        bookingService = new BookingService(clock);
        yoga = new GymClass(1, "Kvällsyoga", LocalDateTime.of(2026, 11, 19, 18, 0), 10);
        anna = new Member(1, "Anna Berg", 34, "anna@example.com", MembershipType.MONTHLY, false);
    }

    @Test
    @DisplayName("Bokad -> Avbokad")
    void bookedCanBeCancelled() {
        Booking booking = bookingService.book(anna, yoga);
        bookingService.cancel(booking.getId());
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());

    }


}