package com.pokemon.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class SeedService {

    private final Map<Long, Random> randomGenerators = new HashMap<>();

    /**
     * Sets a seed for a given Pokémon ID, enabling deterministic random behavior for that Pokémon.
     * @param pokemonId the ID of the Pokémon
     * @param seed the seed value to use
     */
    public void setSeed(Long pokemonId, int seed) {
        randomGenerators.put(pokemonId, new Random(seed));
    }

    /**
     * Removes the seed for a given Pokémon, making its random behavior non-deterministic.
     * @param pokemonId the ID of the Pokémon
     */
    public void removeSeed(Long pokemonId) {
        randomGenerators.remove(pokemonId);
    }

    /**
     * Gets a seeded Random instance for a given Pokémon ID, or a default Random if no seed is set.
     * @param pokemonId the ID of the Pokémon
     * @return a Random instance, seeded if applicable
     */
    public Random getRandom(Long pokemonId) {
        return randomGenerators.getOrDefault(pokemonId, new Random());
    }

    /**
     * Generates a random integer within a specified bound for a given Pokémon ID.
     * This method ensures reproducible randomness if a seed is set.
     * @param pokemonId the ID of the Pokémon
     * @param bound the upper bound (exclusive)
     * @return a random integer within the specified bound
     */
    public int generateRandomInt(Long pokemonId, int bound) {
        return getRandom(pokemonId).nextInt(bound);
    }
}
