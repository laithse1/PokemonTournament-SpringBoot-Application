package com.pokemon.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;


@Component
public class DatabaseInitializer implements CommandLineRunner {

    private final DataSource dataSource;

    public DatabaseInitializer(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Current working directory: " + Paths.get("").toAbsolutePath());
        Path scriptPath = Paths.get("/init-scripts/init.sql");
        System.out.println("Looking for SQL script at: " + scriptPath.toAbsolutePath());

        if (!Files.exists(scriptPath)) {
            throw new IllegalStateException("SQL initialization script not found: " + scriptPath.toAbsolutePath());
        }

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            String script = Files.readString(scriptPath);
            statement.execute(script);
        }
    }
}


