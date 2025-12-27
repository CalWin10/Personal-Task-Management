package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    
    // GET ASSIGNMENTS BY USER ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUserId(@PathVariable Long userId) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
            .body("No assignments found for user id: " + userId);
    }
}
