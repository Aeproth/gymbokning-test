package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {


    @Test
    void memberAged14IsRejected() {

        MemberService service = new MemberService();


        assertThrows(IllegalArgumentException.class, () -> service.register("test person", 14, "test@example.com", MembershipType.MONTHLY, false));


    }


    //Excercise 3 B

    @Test
    void memberAged15CanRegister() {
        MemberService service = new MemberService();
        Member member = service.register("Test person", 15, "test@example.com", MembershipType.MONTHLY, false);
        assertEquals(15, member.getAge());
    }

    @Test
    void memberAged100CanRegister() {
        MemberService service = new MemberService();
        Member member = service.register("Test person", 100, "test@example.com", MembershipType.MONTHLY, false);
        assertEquals(100, member.getAge());
    }

    @Test
    void memberAged10IsRejected() {

        MemberService service = new MemberService();


        assertThrows(IllegalArgumentException.class, () -> service.register("test person", 10, "test@example.com", MembershipType.MONTHLY, false));


    }


}