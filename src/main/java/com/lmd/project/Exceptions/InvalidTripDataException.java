package com.lmd.project.Exceptions;

import java.io.Serial;

public class InvalidTripDataException extends Exception{
    @Serial
    private static final long serialVersionUID=1L;

    public InvalidTripDataException(String message) {
        super(message);
    }
}
