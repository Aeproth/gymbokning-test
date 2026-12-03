package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {

    @Test
    void adultGetsNoDiscount() {

        PriceCalculator calculator = new PriceCalculator();
        Member member = new Member(1, "Anna Berg", 30, "anna@example.com", MembershipType.MONTHLY, false);

        int discount = calculator.getDiscountPercent(member);

        assertEquals(0, discount);

    }

    @Test
    void memberAged65GetsSeniorDiscount() {

        PriceCalculator calculator = new PriceCalculator();
        Member member = new Member(1, "Sara lind", 65, "sara@example.com", MembershipType.MONTHLY, false);
        int discount = calculator.getDiscountPercent(member);

        assertEquals(30, discount);

    }


    //Excercise 3 A

    @Test
    void studentGetsStudentDiscount() {
        PriceCalculator calculator = new PriceCalculator();
        Member member = new Member(1, "Omar", 30, "omar@example.com", MembershipType.MONTHLY, true);
        assertEquals(20, calculator.getDiscountPercent(member));
    }

    @Test
    void memberAged17GetsYouthDiscount() {
        PriceCalculator calculator = new PriceCalculator();
        Member member = new Member(1, "Billy", 17, "billy@example.com", MembershipType.MONTHLY, false);
        assertEquals(25, calculator.getDiscountPercent(member));
    }

    @Test
    void memberAged70GetsSeniorDiscount() {
        PriceCalculator calculator = new PriceCalculator();
        Member member = new Member(1, "Ludwig", 70, "ludwig@example.com", MembershipType.MONTHLY, false);
        assertEquals(30, calculator.getDiscountPercent(member));
    }


}