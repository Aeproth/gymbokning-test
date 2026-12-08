package com.gymbooking.service;

import com.gymbooking.model.Booking;
import com.gymbooking.model.BookingStatus;
import com.gymbooking.model.GymClass;
import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookingIntegrationTest {

    private MemberService memberService;
    private BookingService bookingService;
    private GymClass yoga;

    @BeforeEach
    void setUp() {
        AppClock clock = new AppClock(LocalDateTime.of(2026, 11, 19, 9, 0));
        memberService = new MemberService();
        bookingService = new BookingService(clock);
        yoga = new GymClass(1, "Kvällsyoga",
                LocalDateTime.of(2026, 11, 19, 18, 0), 10);
        bookingService.addClass(yoga);
    }

    @Test
    @DisplayName("Avbokad plats blir ledig igen")
    void cancelledBookingFreesTheSpot() {
        Member anna = memberService.register("Anna Berg", 34,
                "anna@example.com", MembershipType.MONTHLY, false);
        Booking booking = bookingService.book(anna, yoga);
        assertEquals(9, bookingService.getSpotsLeft(yoga));

        bookingService.cancel(booking.getId());

        assertEquals(10, bookingService.getSpotsLeft(yoga));
    }

    @Test
    @DisplayName("Ett fullt pass går inte att boka")
    void fullClassCannotBeBooked() {
        GymClass boxing = new GymClass(2, "Boxning",
                LocalDateTime.of(2026, 11, 19, 17, 0), 2);
        bookingService.addClass(boxing);
        Member anna = memberService.register("Anna Berg", 34,
                "anna@example.com", MembershipType.MONTHLY, false);
        Member sara = memberService.register("Sara Lind", 40,
                "sara@example.com", MembershipType.MONTHLY, false);
        Member erik = memberService.register("Erik Ek", 20,
                "erik@example.com", MembershipType.MONTHLY, false);
        bookingService.book(anna, boxing);
        bookingService.book(sara, boxing);

        assertThrows(IllegalStateException.class,
                () -> bookingService.book(erik, boxing));
    }

    @Test
    @DisplayName("Avbokad bokning räknas inte som aktiv")
    void cancelledBookingIsNotActive() {
        Member anna = memberService.register("Anna Berg", 34,
                "anna@example.com", MembershipType.MONTHLY, false);
        Booking first = bookingService.book(anna, createClass(10, 7));
        bookingService.book(anna, createClass(11, 8));
        bookingService.book(anna, createClass(12, 9));
        bookingService.cancel(first.getId());

        Booking fourth = bookingService.book(anna, createClass(13, 10));

        assertEquals(BookingStatus.BOOKED, fourth.getStatus());
    }

    private GymClass createClass(int id, int hour) {
        GymClass gymClass = new GymClass(id, "Pass " + id,
                LocalDateTime.of(2026, 11, 20, hour, 0), 10);
        bookingService.addClass(gymClass);
        return gymClass;
    }
}
