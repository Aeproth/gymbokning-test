package com.gymbooking.model;

public class Booking {
    private final int id;
    private final Member member;
    private final GymClass gymClass;
    private BookingStatus status;
    private int fee;

    public Booking(int id, Member member, GymClass gymClass) {
        this.id = id;
        this.member = member;
        this.gymClass = gymClass;
        this.status = BookingStatus.BOOKED;
        this.fee = 0;
    }

    public int getId() {
        return id;
    }

    public Member getMember() {
        return member;
    }

    public GymClass getGymClass() {
        return gymClass;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }
}
