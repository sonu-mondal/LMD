package com.lmd.project.Enums;

public enum TripStatus {
    PENDING,       // Trip created but not yet started
    IN_PROGRESS,   // Trip is actively being executed
    COMPLETED,     // All tasks are done, trip is finished
    CANCELLED      // Trip was aborted or rejected

}
