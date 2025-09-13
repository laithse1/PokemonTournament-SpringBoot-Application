package com.pokemon.controller;

import com.pokemon.entity.Battle;
import com.pokemon.entity.Pokemon;
import com.pokemon.service.BattleService;
import com.pokemon.service.PokemonService;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/battle")
@Validated
public class BattleController {

	private static final Logger logger = LoggerFactory.getLogger(BattleController.class);
    private final BattleService battleService;
    private final PokemonService pokemonService;

    public BattleController(BattleService battleService, PokemonService pokemonService) {
        this.battleService = battleService;
        this.pokemonService = pokemonService;
    }

    /**
     * Initiates a battle between two Pokémon.
     *
     * @param pokemon1Id ID of the first Pokémon.
     * @param pokemon2Id ID of the second Pokémon.
     * @return the result of the battle.
     */
    @PostMapping
    public ResponseEntity<Battle> performBattle(
            @RequestParam @NotNull(message = "pokemon1Id cannot be null") Long pokemon1Id,
            @RequestParam @NotNull(message = "pokemon2Id cannot be null") Long pokemon2Id) {

        // Fetch Pokémon
        Pokemon pokemon1 = pokemonService.getPokemonById(pokemon1Id);
        Pokemon pokemon2 = pokemonService.getPokemonById(pokemon2Id);

        // Heal Pokémon if necessary
        preparePokemonForBattle(pokemon1);
        preparePokemonForBattle(pokemon2);
        
        // Validate Pokémon
        validatePokemonBeforeBattle(pokemon1);
        validatePokemonBeforeBattle(pokemon2);

        // Perform battle
        Battle battle = battleService.performBattle(pokemon1Id, pokemon2Id);
        return ResponseEntity.ok(battle);
    }

    /**
     * Retrieves a battle by its ID.
     *
     * @param battleId ID of the battle to retrieve.
     * @return the battle details.
     */
    @GetMapping("/{battleId}")
    public ResponseEntity<Battle> getBattle(
            @PathVariable @NotNull(message = "battleId cannot be null") Long battleId) {

        Battle battle = battleService.getBattle(battleId);
        return ResponseEntity.ok(battle);
    }

    /**
     * Validates if the Pokémon is ready for battle.
     *
     * @param pokemon the Pokémon to validate.
     */
    private void validatePokemonBeforeBattle(Pokemon pokemon) {
        if (pokemon == null) {
            throw new IllegalArgumentException("Pokemon cannot be null.");
        }

        if (pokemon.getSkills() == null || pokemon.getSkills().isEmpty()) {
            throw new IllegalArgumentException("Pokemon " + pokemon.getName() + " has no skills available for battle.");
        }

        if (pokemon.getCurrentHp() <= 0) {
            throw new IllegalArgumentException("Pokemon " + pokemon.getName() + " has no health points (HP) and cannot battle.");
        }
    }
    
    private void preparePokemonForBattle(Pokemon pokemon) {
        if (pokemon.getCurrentHp() <= 0) {
            logger.info("Healing Pokémon: " + pokemon.getName());
            pokemon.setCurrentHp(pokemon.getMaxHp());
        }
    }


}
