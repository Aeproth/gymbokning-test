package com.gymbooking.model;

public class Member {
    private final int id;
    private final String name;
    private final int age;
    private final String email;
    private final MembershipType membershipType;
    private final boolean student;

    public Member(int id, String name, int age, String email, MembershipType membershipType, boolean student) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.membershipType = membershipType;
        this.student = student;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public boolean isStudent() {
        return student;
    }
}
