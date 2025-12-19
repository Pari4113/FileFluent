package com.filefluent.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class FirstController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Backend is connected! Spring boot is ready to start the project.";
    }
}