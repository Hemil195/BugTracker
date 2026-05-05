package com.example.bugtracker.model;

import java.util.Arrays;

public enum BugStatus {
    OPEN,
    IN_PROGRESS,
    CLOSED;

    public static BugStatus from(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Status is required.");
        }

        String normalized = value.trim().toUpperCase();
        return Arrays.stream(values())
                .filter(status -> status.name().equals(normalized))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid status. Allowed values: OPEN, IN_PROGRESS, CLOSED."
                ));
    }
}