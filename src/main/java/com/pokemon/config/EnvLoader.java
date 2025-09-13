package com.pokemon.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class EnvLoader {

    public static void loadEnv() {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(".env")) {
            properties.load(fis);
            for (String key : properties.stringPropertyNames()) {
                String value = properties.getProperty(key);
                System.setProperty(key, value); // Set system property
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load .env file");
        }
    }
}
