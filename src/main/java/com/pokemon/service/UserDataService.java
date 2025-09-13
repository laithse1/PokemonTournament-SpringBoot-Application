package com.pokemon.service;

import com.pokemon.entity.UserData;
import com.pokemon.repository.UserDataRepository;
import com.pokemon.security.EncryptionUtil;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class UserDataService {

    private static final Logger logger = Logger.getLogger(UserDataService.class.getName());
    private final UserDataRepository userDataRepository;
    private static final String ENCRYPTION_KEY = System.getenv("ENCRYPTION_SECRET_KEY") != null
            ? System.getenv("ENCRYPTION_SECRET_KEY")
            : "defaultFallbackKey"; // Fallback key for development or testing

    public UserDataService(UserDataRepository userDataRepository) {
        this.userDataRepository = userDataRepository;
        if (ENCRYPTION_KEY == null || ENCRYPTION_KEY.isEmpty()) {
            logger.warning("ENCRYPTION_SECRET_KEY is not set or empty. Using fallback key.");
        }
    }

    /**
     * Saves user data with encrypted fields for sensitive information.
     *
     * @param userData the UserData object containing user information
     */
    public void saveUserData(UserData userData) {
        try {
            if (ENCRYPTION_KEY == null || ENCRYPTION_KEY.isEmpty()) {
                throw new IllegalStateException("Encryption key is missing or invalid.");
            }

            // Encrypt sensitive fields
            userData.setWins(EncryptionUtil.encrypt(userData.getWins(), ENCRYPTION_KEY));
            userData.setLosses(EncryptionUtil.encrypt(userData.getLosses(), ENCRYPTION_KEY));

            userDataRepository.save(userData);
            logger.info("User data saved successfully with encrypted fields.");
        } catch (RuntimeException e) {
            logger.severe("Encryption key issue: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.severe("Unexpected error during encryption: " + e.getMessage());
            throw new RuntimeException("Error encrypting user data", e);
        }
    }

    /**
     * Retrieves user data by ID, decrypting sensitive fields.
     *
     * @param userId the ID of the user
     * @return the UserData object with decrypted fields
     */
    public UserData getUserData(Long userId) {
        UserData userData = userDataRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

        try {
            if (ENCRYPTION_KEY == null || ENCRYPTION_KEY.isEmpty()) {
                throw new IllegalStateException("Encryption key is missing or invalid.");
            }

            // Decrypt sensitive fields
            userData.setWins(EncryptionUtil.decrypt(userData.getWins(), ENCRYPTION_KEY));
            userData.setLosses(EncryptionUtil.decrypt(userData.getLosses(), ENCRYPTION_KEY));
            logger.info("User data retrieved and decrypted successfully for user ID: " + userId);
        } catch (RuntimeException e) {
            logger.severe("Encryption key issue: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.severe("Unexpected error during decryption: " + e.getMessage());
            throw new RuntimeException("Error decrypting user data", e);
        }

        return userData;
    }
}
