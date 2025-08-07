package com.lmd.project.Exceptions;

public class TaskNotFoundException extends Exception{
    public TaskNotFoundException(String message) {
        super(message);
    }

    public TaskNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    public TaskNotFoundException(Throwable cause) {
        super(cause);
    }

    public TaskNotFoundException(String task, Long id) {
        super("Task with ID " + id + " and name '" + task + "' not found.");
    }
}
