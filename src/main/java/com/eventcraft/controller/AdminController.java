package com.eventcraft.controller;

import com.eventcraft.model.User;
import com.eventcraft.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/users/all")
    public ResponseEntity<List<User>> showAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/users/{userId}/report")
    public ResponseEntity<User> reportUser(@PathVariable String userId) {
        return ResponseEntity.ok(userService.reportUser(userId));
    }

    @PatchMapping("/users/{userId}/promote")
    public ResponseEntity<User> promoteUser(@PathVariable String userId) {
        return ResponseEntity.ok(userService.promoteUser(userId));
    }

    @GetMapping("/me/analytics")
    public ResponseEntity<String> getAnalytics() {
        // Analytics logic would go here
        return ResponseEntity.ok("Analytics data");
    }
}
