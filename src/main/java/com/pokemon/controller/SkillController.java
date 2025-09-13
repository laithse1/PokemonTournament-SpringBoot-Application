package com.pokemon.controller;

import com.pokemon.dto.SkillRequest;
import com.pokemon.entity.Skill;
import com.pokemon.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    /**
     * Retrieves all skills for a given Pokémon, sorted by damage level.
     * @param pokemonId the ID of the Pokémon
     * @return a list of skills for the Pokémon
     */
    @GetMapping("/pokemon/{pokemonId}")
    public ResponseEntity<List<Skill>> getSkillsByPokemon(@PathVariable Long pokemonId) {
        List<Skill> skills = skillService.getSkillsByPokemon(pokemonId);
        return ResponseEntity.ok(skills);
    }

    /**
     * Adds a new skill to a Pokémon.
     * @param skillRequest the request body containing skill details
     * @return the created Skill object
     */
    @PostMapping("/pokemon")
    public ResponseEntity<Skill> addSkillToPokemon(@RequestBody @Valid SkillRequest skillRequest) {
        Skill skill = skillService.addSkillToPokemon(
                skillRequest.getPokemonId(),
                skillRequest.getSkillName(),
                skillRequest.getType(),
                skillRequest.getDamageLevel()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(skill);
    }

    /**
     * Removes a skill by its ID.
     * @param skillId the ID of the skill to remove
     * @return a success message if the skill is removed
     */
    @DeleteMapping("/{skillId}")
    public ResponseEntity<String> removeSkill(@PathVariable Long skillId) {
        skillService.removeSkill(skillId);
        return ResponseEntity.ok("Skill with ID " + skillId + " has been removed successfully.");
    }
}
