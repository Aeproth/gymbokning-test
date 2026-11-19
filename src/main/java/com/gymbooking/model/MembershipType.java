package com.gymbooking.model;

public enum MembershipType {
    MONTHLY("Månadskort"),
    YEARLY("Årskort");

    private final String label;

    MembershipType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
