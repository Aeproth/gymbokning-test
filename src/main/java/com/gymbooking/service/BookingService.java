package com.gymbooking.service;

import com.gymbooking.model.Booking;
import com.gymbooking.model.BookingStatus;
import com.gymbooking.model.GymClass;
import com.gymbooking.model.Member;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    public static final int MAX_ACTIVE_BOOKINGS = 3;
    public static final int LATE_CANCEL_FEE = 50;
    public static final int FREE_CANCEL_MINUTES = 120;

    private final AppClock clock;
    private final List<GymClass> classes = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1;

    public BookingService(AppClock clock) {
        this.clock = clock;
    }

    public void addClass(GymClass gymClass) {
        classes.add(gymClass);
    }

    public List<GymClass> getClasses() {
        return classes;
    }

    public GymClass findClass(int id) {
        for (GymClass gymClass : classes) {
            if (gymClass.getId() == id) {
                return gymClass;
            }
        }
        return null;
    }

    public Booking findBooking(int id) {
        for (Booking booking : bookings) {
            if (booking.getId() == id) {
                return booking;
            }
        }
        return null;
    }

    public int countBookings(GymClass gymClass) {
        int count = 0;
        for (Booking booking : bookings) {
            if (booking.getGymClass() == gymClass) {
                count++;
            }
        }
        return count;
    }

    public int getSpotsLeft(GymClass gymClass) {
        return gymClass.getMaxSpots() - countBookings(gymClass);
    }

    public Booking book(Member member, GymClass gymClass) {
        if (!clock.now().isBefore(gymClass.getStartTime())) {
            throw new IllegalStateException("Passet har redan startat.");
        }
        for (Booking booking : bookings) {
            if (booking.getMember() == member && booking.getGymClass() == gymClass
                    && booking.getStatus() == BookingStatus.BOOKED) {
                throw new IllegalStateException("Du har redan bokat det här passet.");
            }
        }
        if (countBookings(gymClass) > gymClass.getMaxSpots()) {
            throw new IllegalStateException("Passet är fullt.");
        }
        int activeBookings = getBookingsFor(member).size();
        if (activeBookings >= MAX_ACTIVE_BOOKINGS) {
            throw new IllegalStateException("Du kan ha högst " + MAX_ACTIVE_BOOKINGS + " aktiva bokningar.");
        }
        Booking booking = new Booking(nextBookingId++, member, gymClass);
        bookings.add(booking);
        return booking;
    }

    // Returns the fee for the cancellation, 0 if free
    public int cancel(int bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Bokningen finns inte.");
        }
        if (booking.getStatus() != BookingStatus.BOOKED) {
            throw new IllegalStateException("Bokningen kan inte avbokas.");
        }
        LocalDateTime start = booking.getGymClass().getStartTime();
        if (!clock.now().isBefore(start)) {
            throw new IllegalStateException("Passet har redan startat.");
        }
        long minutesLeft = Duration.between(clock.now(), start).toMinutes();
        int fee = 0;
        if (minutesLeft <= FREE_CANCEL_MINUTES) {
            fee = LATE_CANCEL_FEE;
        }
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setFee(fee);
        return fee;
    }

    public void markAttendance(int bookingId, boolean attended) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Bokningen finns inte.");
        }
        if (clock.now().isBefore(booking.getGymClass().getStartTime())) {
            throw new IllegalStateException("Närvaro kan bara registreras när passet har startat.");
        }
        if (attended) {
            booking.setStatus(BookingStatus.ATTENDED);
        } else {
            booking.setStatus(BookingStatus.NO_SHOW);
        }
    }

    public List<Booking> getBookingsFor(Member member) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getMember() == member) {
                result.add(booking);
            }
        }
        return result;
    }

    public List<Booking> getBookingsForClass(GymClass gymClass) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getGymClass() == gymClass) {
                result.add(booking);
            }
        }
        return result;
    }

    // Used for sample data, skips the rules
    public Booking addBooking(Member member, GymClass gymClass, BookingStatus status) {
        Booking booking = new Booking(nextBookingId++, member, gymClass);
        booking.setStatus(status);
        bookings.add(booking);
        return booking;
    }
}
