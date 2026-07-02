package com.example.employeemanagement.controller;

import com.example.employeemanagement.exception.InvalidCredentialsException;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Handles login / logout flows using simple session-based authentication.
 * Credentials are configured in application.properties.
 */
@Controller
public class AuthController {

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    /** Show the login page. If already logged in, redirect to dashboard. */
    @GetMapping("/login")
    public String showLogin(HttpSession session) {
        if (Boolean.TRUE.equals(session.getAttribute("loggedIn"))) {
            return "redirect:/";
        }
        return "login";
    }

    /** Process login form submission. */
    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               HttpSession session,
                               Model model) {

        if (adminUsername.equals(username) && adminPassword.equals(password)) {
            session.setAttribute("loggedIn", true);
            session.setAttribute("loggedInUser", username);
            return "redirect:/";
        }

        // Throw custom exception — caught by GlobalExceptionHandler
        throw new InvalidCredentialsException(username);
    }

    /** Log the user out and invalidate the session. */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
