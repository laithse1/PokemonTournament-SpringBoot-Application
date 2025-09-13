package com.pokemon.security;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Converter
@Component
public class EncryptionConverter implements AttributeConverter<String, String> {

    private static final String ENCRYPTED_PREFIX = "ENC$";
    private final EncryptionConfig encryptionConfig;

    @Autowired
    public EncryptionConverter(EncryptionConfig encryptionConfig) {
        this.encryptionConfig = encryptionConfig;
    }

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return attribute; // No need to encrypt if null or empty
        }

        try {
            String key = encryptionConfig.getSecretKey();
            if (key == null || key.isEmpty()) {
                throw new IllegalStateException("Secret key is not set or is empty.");
            }

            String encryptedValue = EncryptionUtil.encrypt(attribute, key);
            System.out.println("Encrypted value for attribute: " + encryptedValue);
            return ENCRYPTED_PREFIX + encryptedValue; // Add prefix
        } catch (IllegalStateException e) {
            System.err.println("Encryption failed due to missing or invalid key: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during encryption: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to encrypt data", e);
        }
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return dbData; // No need to decrypt if null or empty
        }

        // Check for the encryption prefix
        if (!dbData.startsWith(ENCRYPTED_PREFIX)) {
            System.out.println("Data is not encrypted, returning as is: " + dbData);
            return dbData; // Return plain text directly if no prefix
        }

        // Remove prefix and decrypt
        String encryptedData = dbData.substring(ENCRYPTED_PREFIX.length());
        try {
            String key = encryptionConfig.getSecretKey();
            if (key == null || key.isEmpty()) {
                throw new IllegalStateException("Secret key is not set or is empty.");
            }

            String decryptedValue = EncryptionUtil.decrypt(encryptedData, key);
            System.out.println("Decrypted value for dbData: " + decryptedValue);
            return decryptedValue;
        } catch (IllegalStateException e) {
            System.err.println("Decryption failed due to missing or invalid key: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during decryption: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to decrypt data", e);
        }
    }
}
