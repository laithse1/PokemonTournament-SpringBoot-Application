package com.pokemon.security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.logging.Logger;

public class EncryptionUtil {

    private static final Logger logger = Logger.getLogger(EncryptionUtil.class.getName());
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";
    private static final int AES_KEY_LENGTH = 16; // 128-bit encryption

    /**
     * Encrypts the provided value using AES encryption and encodes it with Base64.
     */
    public static String encrypt(String value, String key) throws Exception {
        logger.info("Starting encryption process for value: " + value);

        SecretKey secretKey = getSecretKey(key);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        byte[] encryptedBytes = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
        String encryptedValue = Base64.getEncoder().encodeToString(encryptedBytes);

        logger.info("Encryption successful. Encrypted value: " + encryptedValue);
        return encryptedValue;
    }

    /**
     * Decrypts the provided Base64 encoded string using AES decryption.
     */
    public static String decrypt(String encryptedData, String key) throws Exception {
        logger.info("Starting decryption process for encrypted data: " + encryptedData);

        SecretKey secretKey = getSecretKey(key);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);

        String decryptedValue = new String(decryptedBytes, StandardCharsets.UTF_8);
        logger.info("Decryption successful. Decrypted value: " + decryptedValue);
        return decryptedValue;
    }

    /**
     * Validates and normalizes the key to meet AES length requirements.
     */
    private static SecretKey getSecretKey(String key) {
        if (key == null || key.isEmpty()) {
            throw new RuntimeException("Encryption key is missing or empty.");
        }

        // Normalize key length
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        if (keyBytes.length < AES_KEY_LENGTH) {
            logger.warning("Key length is less than " + AES_KEY_LENGTH + " bytes. Padding the key.");
            byte[] paddedKey = new byte[AES_KEY_LENGTH];
            System.arraycopy(keyBytes, 0, paddedKey, 0, keyBytes.length);
            keyBytes = paddedKey;
        } else if (keyBytes.length > AES_KEY_LENGTH) {
            logger.warning("Key length is greater than " + AES_KEY_LENGTH + " bytes. Truncating the key.");
            keyBytes = new byte[AES_KEY_LENGTH];
            System.arraycopy(key.getBytes(StandardCharsets.UTF_8), 0, keyBytes, 0, AES_KEY_LENGTH);
        }

        logger.info("Secret key successfully loaded.");
        return new SecretKeySpec(keyBytes, ALGORITHM);
    }
}
