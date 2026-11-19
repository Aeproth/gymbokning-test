package com.gymbooking.service;

import com.gymbooking.model.Member;
import com.gymbooking.model.MembershipType;

import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private final List<Member> members = new ArrayList<>();
    private int nextId = 1;

    public Member register(String name, int age, String email, MembershipType type, boolean student) {
        if (name == null || name.length() < 2 || name.length() > 40) {
            throw new IllegalArgumentException("Namnet måste vara 2–40 tecken.");
        }
        if (age <= 15 || age > 101) {
            throw new IllegalArgumentException("Medlemmen måste vara mellan 15 och 100 år.");
        }
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Ogiltig e-postadress.");
        }
        for (Member existing : members) {
            if (existing.getEmail().equals(email)) {
                throw new IllegalArgumentException("E-postadressen används redan.");
            }
        }
        Member member = new Member(nextId++, name, age, email, type, student);
        members.add(member);
        return member;
    }

    // Used for sample data, skips validation
    public Member add(String name, int age, String email, MembershipType type, boolean student) {
        Member member = new Member(nextId++, name, age, email, type, student);
        members.add(member);
        return member;
    }

    public Member findById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    public List<Member> getAll() {
        return members;
    }
}
