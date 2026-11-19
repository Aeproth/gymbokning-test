package com.gymbooking.model;

import java.time.LocalDateTime;

public class GymClass {
    private final int id;
    private final String name;
    private final LocalDateTime startTime;
    private final int maxSpots;

    public GymClass(int id, String name, LocalDateTime startTime, int maxSpots) {
        this.id = id;
        this.name = name;
        this.startTime = startTime;
        this.maxSpots = maxSpots;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public int getMaxSpots() {
        return maxSpots;
    }
}
