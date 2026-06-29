package com.example.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for handling Hello endpoint requests.
 * Exposes a GET endpoint at /hello that returns plain text response.
 */
@RestController
public class HelloController {

    /**
     * GET endpoint that returns a greeting message.
     * 
     * @return Plain text response "Hello GitHub"
     */
    @GetMapping(value = "/hello", produces = MediaType.TEXT_PLAIN_VALUE)
    public String hello() {
        return "Hello GitHub";
    }
}