package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {
    private PriceCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }


    @ParameterizedTest(name = "{0} år ger {1} %")
    @CsvSource({
            "64, 0",
            "65, 30",
            "66, 30"
    })
    @DisplayName("Pensionärsrabatt, gränsen 65 år")
    void seniorDiscountBoundary(int age, int expectedDiscount) {
        Member member = new Member(1, "Test person", age, "test@example.com", MembershipType.MONTHLY, false);
        int discount = calculator.getDiscountPercent(member);
        assertEquals(expectedDiscount, discount);

    }


    @Test
    void adultGetsNoDiscount() {

        Member member = new Member(1, "Anna Berg", 30, "anna@example.com", MembershipType.MONTHLY, false);

        int discount = calculator.getDiscountPercent(member);

        assertEquals(0, discount);

    }

    @Test
    void memberAged65GetsSeniorDiscount() {

        Member member = new Member(1, "Sara lind", 65, "sara@example.com", MembershipType.MONTHLY, false);
        int discount = calculator.getDiscountPercent(member);

        assertEquals(30, discount);

    }


    //Excercise 3 A

    @Test
    void studentGetsStudentDiscount() {
        Member member = new Member(1, "Omar", 30, "omar@example.com", MembershipType.MONTHLY, true);
        assertEquals(20, calculator.getDiscountPercent(member));
    }

    @Test
    void memberAged17GetsYouthDiscount() {
        Member member = new Member(1, "Billy", 17, "billy@example.com", MembershipType.MONTHLY, false);
        assertEquals(25, calculator.getDiscountPercent(member));
    }

    @Test
    void memberAged70GetsSeniorDiscount() {
        Member member = new Member(1, "Ludwig", 70, "ludwig@example.com", MembershipType.MONTHLY, false);
        assertEquals(30, calculator.getDiscountPercent(member));
    }

    // Dag 6, övning 1A
    @ParameterizedTest(name = "{0} år, student {1}, {2} ger {3} %")
    @CsvSource({
            "17, true, MONTHLY, 25",  "17, true, YEARLY, 25",
            "30, true, MONTHLY, 20",  "30, true, YEARLY, 20",
            "70, true, MONTHLY, 30",  "70, true, YEARLY, 30",
            "17, false, MONTHLY, 25", "17, false, YEARLY, 25",
            "30, false, MONTHLY, 0",  "30, false, YEARLY, 0",
            "70, false, MONTHLY, 30", "70, false, YEARLY, 30"
    })
    @DisplayName("Rabatterna enligt decision table")
    void discountDecisionTable(int age, boolean student,
                               MembershipType type, int expectedDiscount) {
        Member member = new Member(1, "Test Person", age,
                "test@example.com", type, student);

        int discount = calculator.getDiscountPercent(member);

        assertEquals(expectedDiscount, discount);
    }
}
