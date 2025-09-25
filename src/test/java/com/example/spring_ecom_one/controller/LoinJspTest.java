package com.example.spring_ecom_one.controller;

import org.junit.Before;
import org.junit.jupiter.api.Test;

import static net.sourceforge.jwebunit.junit.JWebUnit.*;

public class LoginJspTest {

    @Before
    public void setup() {
        // Base URL for your running Spring Boot app
        setBaseUrl("http://localhost:8080");
    }

    @Test
    public void testLoginFormSubmission() {
        // Go to login page
        beginAt("/login");

        // Verify the login form exists
        assertTitleEquals("Login Page");
        assertFormPresent();
        assertTextPresent("Username");
        assertTextPresent("Password");

        // Fill in the form
        setTextField("username", "Alice");
        setTextField("password", "secret");

        // Submit form
        submit();

        // Check the welcome page
        assertTitleEquals("Welcome");
        assertTextPresent("Welcome, Alice");
        assertTextPresent("Your password is: secret");
    }
}
