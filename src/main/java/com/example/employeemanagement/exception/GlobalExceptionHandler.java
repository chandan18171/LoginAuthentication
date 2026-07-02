package com.example.employeemanagement.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler that catches application-wide exceptions
 * and renders appropriate error views.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles InvalidCredentialsException — shown when login fails.
     */
    @ExceptionHandler(InvalidCredentialsException.class)
    public String handleInvalidCredentials(InvalidCredentialsException ex, Model model) {
        model.addAttribute("errorTitle", "Login Failed");
        model.addAttribute("errorMessage", "The username or password you entered is incorrect.");
        model.addAttribute("username", ex.getUsername());
        model.addAttribute("hint", "Please go back and try again with valid credentials.");
        return "error"; // renders templates/error.html
    }

    /**
     * Generic fallback handler for any unexpected runtime exceptions.
     */
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Unexpected Error");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("username", "");
        model.addAttribute("hint", "Please contact the system administrator if this problem persists.");
        return "error";
    }
}
