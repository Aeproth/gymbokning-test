package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.Test;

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


}