package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {
    private MemberService service;

    @BeforeEach
    void setUp() {
        service = new MemberService();
    }


    @ParameterizedTest(name = "{0} år registreras")
    @CsvSource({"15", "100"})
    @DisplayName("Åldrar som ska godkännas")
    void validAgeIsAccepted(int age) {
        Member member = service.register("Test person", age, "test@example.com", MembershipType.MONTHLY, false);
        assertEquals(age, member.getAge());
    }

    @ParameterizedTest(name = "{0} år nekas")
    @CsvSource({"14", "101"})
    @DisplayName("Åldrar som ska nekas")
    void invalidAgeIsRejected(int age) {
        assertThrows(IllegalArgumentException.class, () -> service.register("Test person", age, "test@example.com", MembershipType.MONTHLY, false));

    }


    @Test
    void memberAged14IsRejected() {


        assertThrows(IllegalArgumentException.class,
                () -> service.register("test person", 14, "test@example.com", MembershipType.MONTHLY, false));


    }


    //Excercise 3 B

    @Test
    void memberAged15CanRegister() {
        Member member = service.register("Test person", 15, "test@example.com", MembershipType.MONTHLY, false);
        assertEquals(15, member.getAge());
    }

    @Test
    void memberAged100CanRegister() {
        Member member = service.register("Test person", 100, "test@example.com", MembershipType.MONTHLY, false);
        assertEquals(100, member.getAge());
    }

    @Test
    void memberAged10IsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.register("test person", 10, "test@example.com", MembershipType.MONTHLY, false));

    }


}