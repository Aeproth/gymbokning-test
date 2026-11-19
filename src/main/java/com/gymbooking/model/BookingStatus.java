package com.gymbooking.model;

public enum BookingStatus {
    BOOKED("Bokad"),
    CANCELLED("Avbokad"),
    ATTENDED("Närvarande"),
    NO_SHOW("Uteblev");

    private final String label;

    BookingStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
