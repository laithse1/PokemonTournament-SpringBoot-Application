package com.pokemon.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class EncryptionConfig {

    @Value("${ENCRYPTION_SECRET_KEY:#{null}}") // Set default as null if not available
    private String secretKey;

    @Autowired
    private ConfigurableEnvironment env;

    public String getSecretKey() {
        return secretKey;
    }

    @PostConstruct
    private void setSecretKeyInEnvironment() {
        if (secretKey == null) {
            try {
                // Adjust the path to point to your .env file in the project root
                String loadedKey = Files.lines(Paths.get("D:\\My D drive 2024-Oct\\SoftwareArchRepo\\PokemonTournament\\.env"))
                                        .filter(line -> line.startsWith("ENCRYPTION_SECRET_KEY="))
                                        .map(line -> line.split("=")[1].trim())
                                        .findFirst()
                                        .orElseThrow(() -> new RuntimeException("ENCRYPTION_SECRET_KEY not found in .env file"));

                env.getSystemProperties().put("ENCRYPTION_SECRET_KEY", loadedKey);
                this.secretKey = loadedKey; // Update the field
                System.out.println("Loaded secret key from dotenv: " + loadedKey);
            } catch (Exception e) {
                System.err.println("Failed to load secret key: " + e.getMessage());
            }
        }
    }
}
