package com.lmd.project.Exceptions;

import java.io.Serial;

public class TripNotFoundException extends Exception{
    @Serial
    private static final long serialVersionUID = 1L;

    public TripNotFoundException(String message, Long id) {
        super(message);
    }
}
