package com.example.employeemanagement.exception;

/**
 * Custom exception thrown when a user submits incorrect login credentials.
 */
public class InvalidCredentialsException extends RuntimeException {

    private final String username;

    public InvalidCredentialsException(String username) {
        super("Invalid credentials supplied for user: " + username);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
