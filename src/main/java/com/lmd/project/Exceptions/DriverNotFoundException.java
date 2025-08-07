package com.lmd.project.Exceptions;

public class DriverNotFoundException extends Exception{
    public DriverNotFoundException(String message) {
        super(message);
    }

    public DriverNotFoundException(String message, Throwable cause) {
        super();
    }

    public DriverNotFoundException(Throwable cause) {
        super();
    }

    public DriverNotFoundException(String driver, Long id) {
        super("Driver with name '" + driver + "' and ID '" + id + "' not found.");
    }
}
