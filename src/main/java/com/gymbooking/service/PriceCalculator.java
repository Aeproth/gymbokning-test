package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;

public class PriceCalculator {
    public static final int MONTHLY_PRICE = 399;
    public static final int YEARLY_PRICE = 3990;

    public static final int YOUTH_DISCOUNT = 25;
    public static final int STUDENT_DISCOUNT = 20;
    public static final int SENIOR_DISCOUNT = 30;

    public int getBasePrice(MembershipType type) {
        if (type == MembershipType.YEARLY) {
            return YEARLY_PRICE;
        }
        return MONTHLY_PRICE;
    }

    // Returns the discount in percent. Only one discount is used.
    public int getDiscountPercent(Member member) {
        if (member.isStudent() && member.getMembershipType() == MembershipType.MONTHLY) {
            return STUDENT_DISCOUNT;
        }
        if (member.getAge() < 19) {
            return YOUTH_DISCOUNT;
        }
        if (member.getAge() > 65) {
            return SENIOR_DISCOUNT;
        }
        return 0;
    }

    public int calculatePrice(Member member) {
        int basePrice = getBasePrice(member.getMembershipType());
        int discount = getDiscountPercent(member);
        return (int) Math.round(basePrice * (100 - discount) / 100.0);
    }
}
