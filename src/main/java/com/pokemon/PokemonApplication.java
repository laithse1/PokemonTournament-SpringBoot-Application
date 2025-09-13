package com.pokemon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import com.pokemon.config.EnvLoader;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.pokemon.entity")
public class PokemonApplication {
    //main method
	public static void main(String[] args) {
		
		 // Load environment variables from .env file
        //EnvLoader.loadEnv();
        
        
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing() // optional, ignores if .env file is missing
                .ignoreIfMalformed() // optional, ignores if .env is malformed
                .load();

       // Verify that the ENCRYPTION_SECRET_KEY is being loaded
       System.out.println("Loaded secret key from dotenv: " + dotenv.get("ENCRYPTION_SECRET_KEY"));


		SpringApplication.run(PokemonApplication.class, args);
	}

}
