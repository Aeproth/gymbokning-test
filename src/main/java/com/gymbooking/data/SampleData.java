package com.gymbooking.data;

import com.gymbooking.model.BookingStatus;
import com.gymbooking.model.GymClass;
import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import com.gymbooking.service.BookingService;
import com.gymbooking.service.MemberService;

import java.time.LocalDateTime;

public class SampleData {
    public static final LocalDateTime START_TIME = LocalDateTime.of(2026, 11, 19, 9, 0);

    public static void load(MemberService memberService, BookingService bookingService) {
        Member anna = memberService.add("Anna Berg", 34, "anna.berg@example.com", MembershipType.MONTHLY, false);
        Member omar = memberService.add("Omar Said", 19, "omar.said@example.com", MembershipType.YEARLY, true);
        Member sara = memberService.add("Sara Lind", 65, "sara.lind@example.com", MembershipType.MONTHLY, false);
        Member leila = memberService.add("Leila Haddad", 66, "leila.haddad@example.com", MembershipType.MONTHLY, true);
        Member erik = memberService.add("Erik Ek", 16, "erik.ek@example.com", MembershipType.YEARLY, false);

        GymClass early = new GymClass(1, "Tidigt pass", LocalDateTime.of(2026, 11, 19, 7, 0), 10);
        GymClass yoga = new GymClass(2, "Morgonyoga", LocalDateTime.of(2026, 11, 19, 10, 30), 12);
        GymClass spinning = new GymClass(3, "Spinning", LocalDateTime.of(2026, 11, 19, 11, 0), 20);
        GymClass lunch = new GymClass(4, "Lunchpass", LocalDateTime.of(2026, 11, 19, 12, 0), 3);
        GymClass eveningYoga = new GymClass(5, "Kvällsyoga", LocalDateTime.of(2026, 11, 19, 18, 0), 15);
        GymClass crossfit = new GymClass(6, "Crossfit", LocalDateTime.of(2026, 11, 20, 7, 0), 10);
        GymClass boxing = new GymClass(7, "Boxning", LocalDateTime.of(2026, 11, 19, 17, 0), 2);

        bookingService.addClass(early);
        bookingService.addClass(yoga);
        bookingService.addClass(spinning);
        bookingService.addClass(lunch);
        bookingService.addClass(eveningYoga);
        bookingService.addClass(crossfit);
        bookingService.addClass(boxing);

        bookingService.addBooking(anna, early, BookingStatus.BOOKED);
        bookingService.addBooking(omar, early, BookingStatus.CANCELLED);
        bookingService.addBooking(anna, spinning, BookingStatus.BOOKED);
        bookingService.addBooking(omar, lunch, BookingStatus.BOOKED);
        bookingService.addBooking(sara, lunch, BookingStatus.CANCELLED);
        bookingService.addBooking(leila, yoga, BookingStatus.BOOKED);
        bookingService.addBooking(leila, eveningYoga, BookingStatus.BOOKED);
        bookingService.addBooking(leila, crossfit, BookingStatus.CANCELLED);
        bookingService.addBooking(erik, eveningYoga, BookingStatus.BOOKED);
    }
}
