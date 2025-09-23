package com.lmd.project.Exceptions;

import java.io.Serial;

public class TripNotFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 1L;

    // throw this exception when a trip is not found
    public TripNotFoundException() {
        super("Trip not found");
    }
    public TripNotFoundException(String message, Long id) {
       super(message);

    }
}
