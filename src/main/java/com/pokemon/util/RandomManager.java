package com.pokemon.util;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class RandomManager {

	
	private static Random random = new Random();
    /**
     * Generates a random integer within the specified bound.
     *
     * @param bound the upper bound (exclusive).
     * @return a random integer between 0 (inclusive) and bound (exclusive).
     * @throws IllegalArgumentException if the bound is non-positive.
     */
    public static int getRandomInt(int bound) {
        if (bound <= 0) {
            throw new IllegalArgumentException("Bound must be positive.");
        }
        return ThreadLocalRandom.current().nextInt(bound);
    }

    /**
     * Generates a random boolean based on the specified probability.
     *
     * @param probability the probability (0.0 to 1.0) of returning true.
     * @return true if the random number is less than the probability; false otherwise.
     * @throws IllegalArgumentException if the probability is out of range.
     */
    public static boolean getRandomBoolean(double probability) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("Probability must be between 0.0 and 1.0");
        }
        return ThreadLocalRandom.current().nextDouble() < probability;
    }
    
    
    public static void setSeed(long seed) {
        random = new Random(seed);
    }

    public static void resetSeed() {
        random = new Random();
    }
}
