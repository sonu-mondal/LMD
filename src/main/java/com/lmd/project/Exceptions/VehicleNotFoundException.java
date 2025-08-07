package com.lmd.project.Exceptions;

public class VehicleNotFoundException extends Exception{
    public VehicleNotFoundException(String message) {
        super(message);
    }

    public VehicleNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    public VehicleNotFoundException(Throwable cause) {
        super(cause);
    }
    public VehicleNotFoundException() {
        super("Vehicle not found");
    }

    public VehicleNotFoundException(String vehicle, Long id) {
        super("Vehicle of type " + vehicle + " with ID " + id + " not found");
    }
}
