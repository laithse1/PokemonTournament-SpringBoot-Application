package com.pokemon.controller;

import com.pokemon.dto.PokemonDTO;
import com.pokemon.entity.Pokemon;
import com.pokemon.entity.Skill;
import com.pokemon.service.PokemonService;
import com.pokemon.service.SeedService;
import com.pokemon.service.SkillService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pokemon")
@Validated
public class PokemonController {
    private final PokemonService pokemonService;
    private final SkillService skillService;
    private final SeedService seedService;

    public PokemonController(PokemonService pokemonService, SkillService skillService, SeedService seedService) {
        this.pokemonService = pokemonService;
        this.skillService = skillService;
        this.seedService = seedService;
    }

    @GetMapping
public ResponseEntity<List<Pokemon>> getAllPokemon() {
    List<Pokemon> pokemons = pokemonService.getAllPokemon();
    List<Pokemon> response = new ArrayList<>();
    pokemons.forEach(pokemon -> {
        List<Skill> skills = skillService.getSkillsByPokemon(pokemon.getId());

        pokemon.setSkills(skills);
        response.add(pokemon);
    });

    System.out.println("***** GETTING POKEMONS: " + response);
    return ResponseEntity.ok(response);
}

    @GetMapping("/name/{name}")
    public ResponseEntity<Pokemon> getPokemonInfo(@PathVariable @NotBlank String name) {
        Pokemon pokemon = pokemonService.getPokemonInfo(name);
        return ResponseEntity.ok(pokemon);
    }

    @GetMapping("/{pokemonId}/skills")
    public ResponseEntity<List<Skill>> getPokemonSkills(@PathVariable @NotNull @Min(1) Long pokemonId) {
        List<Skill> skills = skillService.getSkillsByPokemon(pokemonId);
        return ResponseEntity.ok(skills);
    }

    @PutMapping("/{pokemonId}/hp")
    public ResponseEntity<Void> updatePokemonHp(@PathVariable @NotNull @Min(1) Long pokemonId, 
                                                @RequestParam @Min(0) int newHp) {
        pokemonService.updateHp(pokemonId, newHp);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{pokemonId}/seed")
    public ResponseEntity<Void> setSeed(@PathVariable @NotNull @Min(1) Long pokemonId, 
                                        @RequestParam @Min(0) int seed) {
        seedService.setSeed(pokemonId, seed);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{pokemonId}/seed")
    public ResponseEntity<Void> removeSeed(@PathVariable @NotNull @Min(1) Long pokemonId) {
        seedService.removeSeed(pokemonId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{pokemonId}/skills")
    public ResponseEntity<Skill> addSkill(@PathVariable @NotNull @Min(1) Long pokemonId, 
                                          @RequestParam @NotBlank String name,
                                          @RequestParam @NotBlank String type, 
                                          @RequestParam @Min(0) int damageLevel) {
        Skill skill = skillService.addSkillToPokemon(pokemonId, name, type, damageLevel);
        return ResponseEntity.ok(skill);
    }

    @DeleteMapping("/skills/{skillId}")
    public ResponseEntity<Void> removeSkill(@PathVariable @NotNull @Min(1) Long skillId) {
        skillService.removeSkill(skillId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/filter")
    public ResponseEntity<List<PokemonDTO>> getFilteredPokemon(@RequestParam(required = false) @Min(0) Integer statLimit) {
        List<PokemonDTO> filteredPokemon = pokemonService.getPokemonByStatLimit(statLimit).stream()
                .map(pokemonService::convertToMinimalDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filteredPokemon);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<PokemonDTO> getPokemonDetails(@PathVariable @NotNull @Min(1) Long id) {
        PokemonDTO pokemonDTO = pokemonService.convertToDTO(pokemonService.getPokemonById(id));
        return ResponseEntity.ok(pokemonDTO);
    }
    
   


}
