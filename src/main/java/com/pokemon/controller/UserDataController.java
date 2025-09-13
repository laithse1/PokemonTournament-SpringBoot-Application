package com.pokemon.controller;

import com.pokemon.entity.UserData;
import com.pokemon.service.UserDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/userdata")
public class UserDataController {

    private final UserDataService userDataService;

    public UserDataController(UserDataService userDataService) {
        this.userDataService = userDataService;
    }

    /**
     * Save or update user data.
     * 
     * @param userData the user data to save
     * @return ResponseEntity with status 200 (OK) and a success message
     */
    @PostMapping
    public ResponseEntity<String> saveUserData(@RequestBody UserData userData) {
        try {
            userDataService.saveUserData(userData);
            return ResponseEntity.ok("User data saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to save user data: " + e.getMessage());
        }
    }

    /**
     * Retrieve user data by user ID.
     * 
     * @param userId the ID of the user
     * @return ResponseEntity containing the user data
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserData> getUserData(@PathVariable Long userId) {
        try {
            UserData userData = userDataService.getUserData(userId);
            return ResponseEntity.ok(userData);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(null); // Handle "User not found" scenario
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null); // Handle decryption or other errors
        }
    }
}
