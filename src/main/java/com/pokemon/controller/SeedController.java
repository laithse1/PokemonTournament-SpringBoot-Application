package com.pokemon.controller;

import com.pokemon.service.SeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seeds")
public class SeedController {

    private final SeedService seedService;

    public SeedController(SeedService seedService) {
        this.seedService = seedService;
    }

    /**
     * Set a seed for a Pokémon.
     * 
     * @param pokemonId the ID of the Pokémon
     * @param seed the seed value to set
     * @return ResponseEntity with status 200 (OK)
     */
    @PostMapping("/{pokemonId}/set")
    public ResponseEntity<String> setSeed(
            @PathVariable Long pokemonId,
            @RequestParam int seed) {
        seedService.setSeed(pokemonId, seed);
        return ResponseEntity.ok("Seed set for Pokémon ID " + pokemonId + " with seed " + seed);
    }

    /**
     * Remove the seed for a Pokémon, making its behavior non-deterministic.
     * 
     * @param pokemonId the ID of the Pokémon
     * @return ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/{pokemonId}/remove")
    public ResponseEntity<String> removeSeed(@PathVariable Long pokemonId) {
        seedService.removeSeed(pokemonId);
        return ResponseEntity.ok("Seed removed for Pokémon ID " + pokemonId);
    }

    /**
     * Generate a random integer for a Pokémon ID within a specified bound.
     * 
     * @param pokemonId the ID of the Pokémon
     * @param bound the upper bound (exclusive) for the random integer
     * @return ResponseEntity containing the generated random integer
     */
    @GetMapping("/{pokemonId}/generate")
    public ResponseEntity<Integer> generateRandomInt(
            @PathVariable Long pokemonId,
            @RequestParam int bound) {
        if (bound <= 0) {
            return ResponseEntity.badRequest().body(null);
        }
        int randomInt = seedService.generateRandomInt(pokemonId, bound);
        return ResponseEntity.ok(randomInt);
    }

    /**
     * Get the current state of a Pokémon's seeded randomness.
     * 
     * @param pokemonId the ID of the Pokémon
     * @return ResponseEntity indicating whether the Pokémon has a seed set
     */
    @GetMapping("/{pokemonId}/status")
    public ResponseEntity<String> getSeedStatus(@PathVariable Long pokemonId) {
        boolean isSeeded = seedService.getRandom(pokemonId) != null;
        String message = isSeeded ? "Pokémon ID " + pokemonId + " has a seeded Random instance." 
                                  : "Pokémon ID " + pokemonId + " does not have a seeded Random instance.";
        return ResponseEntity.ok(message);
    }
}
