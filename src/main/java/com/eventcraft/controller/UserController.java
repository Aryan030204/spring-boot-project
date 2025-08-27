package com.eventcraft.controller;

import com.eventcraft.model.User;
import com.eventcraft.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<User> getMyProfile(Principal principal) {
        // In a real app, you'd get the user ID from the Principal
        // For now, we'll assume a way to get the current user's ID
        String userId = "some-user-id"; // Placeholder
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    @PutMapping("/profile")
    public ResponseEntity<User> updateProfile(Principal principal, @RequestBody User user) {
        String userId = "some-user-id"; // Placeholder
        return ResponseEntity.ok(userService.updateUserProfile(userId, user));
    }

    @DeleteMapping("/profile")
    public ResponseEntity<Void> deleteProfile(Principal principal) {
        String userId = "some-user-id"; // Placeholder
        userService.deleteUserProfile(userId);
        return ResponseEntity.ok().build();
    }
}
