package com.eventcraft.service;

import com.eventcraft.model.User;
import com.eventcraft.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUserProfile(String userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public User updateUserProfile(String userId, User user) {
        Optional<User> existingUser = userRepository.findById(userId);
        if (existingUser.isPresent()) {
            User updatedUser = existingUser.get();
            updatedUser.setFirstName(user.getFirstName());
            updatedUser.setLastName(user.getLastName());
            // Add other fields to update as needed
            return userRepository.save(updatedUser);
        }
        return null;
    }

    public void deleteUserProfile(String userId) {
        userRepository.deleteById(userId);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User reportUser(String userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            User reportedUser = user.get();
            // Logic to add a report
            return userRepository.save(reportedUser);
        }
        return null;
    }

    public User promoteUser(String userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            User promotedUser = user.get();
            promotedUser.setRole(User.Role.ORGANIZER); // Promote to ORGANIZER
            return userRepository.save(promotedUser);
        }
        return null;
    }
}
