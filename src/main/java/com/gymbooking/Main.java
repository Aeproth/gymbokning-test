package com.gymbooking;

import com.gymbooking.data.SampleData;
import com.gymbooking.model.Booking;
import com.gymbooking.model.GymClass;
import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import com.gymbooking.service.AppClock;
import com.gymbooking.service.BookingService;
import com.gymbooking.service.MemberService;
import com.gymbooking.service.PriceCalculator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final Scanner scanner = new Scanner(System.in);
    private static final AppClock clock = new AppClock(SampleData.START_TIME);
    private static final MemberService memberService = new MemberService();
    private static final BookingService bookingService = new BookingService(clock);
    private static final PriceCalculator priceCalculator = new PriceCalculator();

    public static void main(String[] args) {
        SampleData.load(memberService, bookingService);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine().trim());
            System.out.println();
            try {
                switch (choice) {
                    case 1 -> registerMember();
                    case 2 -> showMembers();
                    case 3 -> showClasses();
                    case 4 -> bookClass();
                    case 5 -> cancelBooking();
                    case 6 -> showBookings();
                    case 7 -> showPrice();
                    case 8 -> registerAttendance();
                    case 9 -> setClock();
                    case 0 -> running = false;
                    default -> System.out.println("Välj ett alternativ från menyn.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Fel: " + e.getMessage());
            }
        }
        System.out.println("Hej då!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== GymBokning ===");
        System.out.println("Klockan är " + clock.now().format(TIME_FORMAT));
        System.out.println("1. Registrera medlem");
        System.out.println("2. Visa medlemmar");
        System.out.println("3. Visa pass");
        System.out.println("4. Boka pass");
        System.out.println("5. Avboka pass");
        System.out.println("6. Visa bokningar för en medlem");
        System.out.println("7. Räkna ut pris för medlemskap");
        System.out.println("8. Registrera närvaro (personal)");
        System.out.println("9. Ställ in klockan");
        System.out.println("0. Avsluta");
        System.out.print("Välj: ");
    }

    private static void registerMember() {
        System.out.print("Namn: ");
        String name = scanner.nextLine();
        int age = readInt("Ålder: ");
        System.out.print("E-post: ");
        String email = scanner.nextLine().trim();
        MembershipType type = readMembershipType();
        boolean student = readYesNo("Student (J/N): ");

        Member member = memberService.register(name, age, email, type, student);
        System.out.println("Medlemmen " + member.getName() + " är registrerad med id " + member.getId() + ".");
    }

    private static void showMembers() {
        System.out.println("Id | Namn | Ålder | E-post | Medlemskap | Student");
        for (Member member : memberService.getAll()) {
            System.out.println(member.getId() + " | " + member.getName() + " | " + member.getAge() + " | "
                    + member.getEmail() + " | " + member.getMembershipType().getLabel() + " | "
                    + (member.isStudent() ? "Ja" : "Nej"));
        }
    }

    private static void showClasses() {
        System.out.println("Id | Pass | Start | Platser kvar");
        for (GymClass gymClass : bookingService.getClasses()) {
            System.out.println(gymClass.getId() + " | " + gymClass.getName() + " | "
                    + gymClass.getStartTime().format(TIME_FORMAT) + " | "
                    + bookingService.getSpotsLeft(gymClass) + " av " + gymClass.getMaxSpots());
        }
    }

    private static void bookClass() {
        Member member = readMember();
        GymClass gymClass = readClass();
        Booking booking = bookingService.book(member, gymClass);
        System.out.println(member.getName() + " är bokad på " + gymClass.getName()
                + ". Bokningens id är " + booking.getId() + ".");
    }

    private static void cancelBooking() {
        int bookingId = readInt("Bokningens id: ");
        int fee = bookingService.cancel(bookingId);
        if (fee > 0) {
            System.out.println("Bokningen är avbokad. Sen avbokning, avgift " + fee + " kr.");
        } else {
            System.out.println("Bokningen är avbokad utan avgift.");
        }
    }

    private static void showBookings() {
        Member member = readMember();
        List<Booking> bookings = bookingService.getBookingsFor(member);
        if (bookings.isEmpty()) {
            System.out.println(member.getName() + " har inga bokningar.");
            return;
        }
        System.out.println("Bokningar för " + member.getName() + ":");
        System.out.println("Id | Pass | Start | Status | Avgift");
        for (Booking booking : bookings) {
            System.out.println(booking.getId() + " | " + booking.getGymClass().getName() + " | "
                    + booking.getGymClass().getStartTime().format(TIME_FORMAT) + " | "
                    + booking.getStatus().getLabel() + " | " + booking.getFee() + " kr");
        }
    }

    private static void showPrice() {
        Member member = readMember();
        int basePrice = priceCalculator.getBasePrice(member.getMembershipType());
        int discount = priceCalculator.getDiscountPercent(member);
        int price = priceCalculator.calculatePrice(member);
        System.out.println(member.getName() + ", " + member.getMembershipType().getLabel());
        System.out.println("Ordinarie pris: " + basePrice + " kr");
        System.out.println("Rabatt: " + discount + " %");
        System.out.println("Att betala: " + price + " kr");
    }

    private static void registerAttendance() {
        GymClass gymClass = readClass();
        List<Booking> bookings = bookingService.getBookingsForClass(gymClass);
        if (bookings.isEmpty()) {
            System.out.println("Passet har inga bokningar.");
            return;
        }
        System.out.println("Id | Medlem | Status");
        for (Booking booking : bookings) {
            System.out.println(booking.getId() + " | " + booking.getMember().getName() + " | "
                    + booking.getStatus().getLabel());
        }
        int bookingId = readInt("Bokningens id: ");
        boolean attended = readYesNo("Var medlemmen där? (J/N): ");
        bookingService.markAttendance(bookingId, attended);
        System.out.println("Närvaron är registrerad.");
    }

    private static void setClock() {
        System.out.print("Ny tid (åååå-mm-dd tt:mm): ");
        String input = scanner.nextLine().trim();
        try {
            clock.set(LocalDateTime.parse(input, TIME_FORMAT));
            System.out.println("Klockan är nu " + clock.now().format(TIME_FORMAT) + ".");
        } catch (DateTimeParseException e) {
            System.out.println("Fel: Skriv tiden som 2026-11-19 09:00.");
        }
    }

    private static Member readMember() {
        int id = readInt("Medlemmens id: ");
        Member member = memberService.findById(id);
        if (member == null) {
            throw new IllegalArgumentException("Medlemmen finns inte.");
        }
        return member;
    }

    private static GymClass readClass() {
        int id = readInt("Passets id: ");
        GymClass gymClass = bookingService.findClass(id);
        if (gymClass == null) {
            throw new IllegalArgumentException("Passet finns inte.");
        }
        return gymClass;
    }

    private static MembershipType readMembershipType() {
        while (true) {
            System.out.print("Månadskort eller årskort (M/Å): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("M")) {
                return MembershipType.MONTHLY;
            }
            if (input.equals("Å") || input.equals("A")) {
                return MembershipType.YEARLY;
            }
            System.out.println("Skriv M eller Å.");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("J")) {
                return true;
            }
            if (input.equals("N")) {
                return false;
            }
            System.out.println("Skriv J eller N.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett heltal.");
            }
        }
    }
}
