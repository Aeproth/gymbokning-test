package com.gymbooking.service;

import java.time.LocalDateTime;

// The app uses its own clock so that time can be set when testing.
public class AppClock {
    private LocalDateTime now;

    public AppClock(LocalDateTime start) {
        this.now = start;
    }

    public LocalDateTime now() {
        return now;
    }

    public void set(LocalDateTime time) {
        this.now = time;
    }
}
