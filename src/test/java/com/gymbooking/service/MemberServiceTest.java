package com.gymbooking.service;

import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {


    @Test
    void memberAged14IsRejected() {

        MemberService service = new MemberService();


        assertThrows(IllegalArgumentException.class, () -> service.register("test person", 14, "test@example.com", MembershipType.MONTHLY, false));


    }


}