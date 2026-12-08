package com.gymbooking.service;

import com.gymbooking.model.Booking;
import com.gymbooking.model.BookingStatus;
import com.gymbooking.model.GymClass;
import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookingServiceTest {

    private AppClock clock;
    private BookingService bookingService;
    private GymClass yoga;
    private Member anna;

    @BeforeEach
    void setUp() {
        clock = new AppClock(LocalDateTime.of(2026, 11, 19, 9, 0));
        bookingService = new BookingService(clock);
        yoga = new GymClass(1, "Kvällsyoga",
                LocalDateTime.of(2026, 11, 19, 18, 0), 10);
        bookingService.addClass(yoga);
        anna = new Member(1, "Anna Berg", 34,
                "anna@example.com", MembershipType.MONTHLY, false);
    }

    @ParameterizedTest(name = "{0} min kvar ger {1} kr")
    @CsvSource({
            "121, 0",
            "120, 0",
            "119, 50"
    })
    @DisplayName("Avgift vid avbokning, gränsen 2 timmar")
    void cancellationFeeBoundary(int minutesLeft, int expectedFee) {
        clock.set(yoga.getStartTime().minusMinutes(minutesLeft));
        Booking booking = bookingService.book(anna, yoga);

        int fee = bookingService.cancel(booking.getId());

        assertEquals(expectedFee, fee);
    }

    @Test
    @DisplayName("Bokad → Avbokad")
    void bookedCanBeCancelled() {
        Booking booking = bookingService.book(anna, yoga);

        bookingService.cancel(booking.getId());

        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
    }

    @Test
    @DisplayName("Bokad → Närvarande")
    void bookedCanBecomeAttended() {
        Booking booking = bookingService.book(anna, yoga);
        clock.set(yoga.getStartTime().plusMinutes(5));

        bookingService.markAttendance(booking.getId(), true);

        assertEquals(BookingStatus.ATTENDED, booking.getStatus());
    }

    @Test
    @DisplayName("Bokad → Uteblev")
    void bookedCanBecomeNoShow() {
        Booking booking = bookingService.book(anna, yoga);
        clock.set(yoga.getStartTime().plusMinutes(5));

        bookingService.markAttendance(booking.getId(), false);

        assertEquals(BookingStatus.NO_SHOW, booking.getStatus());
    }

    @Test
    @DisplayName("Avbokad → Avbokad ska nekas")
    void cancelledCannotBeCancelledAgain() {
        Booking booking = bookingService.book(anna, yoga);
        bookingService.cancel(booking.getId());

        assertThrows(IllegalStateException.class,
                () -> bookingService.cancel(booking.getId()));
    }

    @Test
    @DisplayName("Avbokad → Närvarande ska nekas")
    void cancelledCannotBecomeAttended() {
        Booking booking = bookingService.book(anna, yoga);
        bookingService.cancel(booking.getId());
        clock.set(yoga.getStartTime().plusMinutes(5));

        assertThrows(IllegalStateException.class,
                () -> bookingService.markAttendance(booking.getId(), true));
    }

    @Test
    @DisplayName("Närvarande → Uteblev ska nekas")
    void attendedCannotBecomeNoShow() {
        Booking booking = bookingService.book(anna, yoga);
        clock.set(yoga.getStartTime().plusMinutes(5));
        bookingService.markAttendance(booking.getId(), true);

        assertThrows(IllegalStateException.class,
                () -> bookingService.markAttendance(booking.getId(), false));
    }
}
