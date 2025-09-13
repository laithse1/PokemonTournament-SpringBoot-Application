package com.pokemon.service;

import com.pokemon.entity.Pokemon;
import com.pokemon.entity.Skill;
import com.pokemon.exception.PokemonNotFoundException;
import com.pokemon.exception.ResourceNotFoundException;
import com.pokemon.repository.PokemonRepository;
import com.pokemon.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class SkillService {
    private final SkillRepository skillRepository;
    private final PokemonRepository pokemonRepository;

    public SkillService(SkillRepository skillRepository, PokemonRepository pokemonRepository) {
        this.skillRepository = skillRepository;
        this.pokemonRepository = pokemonRepository;
    }

    public List<Skill> getSkillsByPokemon(Long pokemonId) {
        return skillRepository.findByPokemonId(pokemonId).stream()
                .sorted(Comparator.comparingInt(Skill::getDamageLevel))
                .toList();
    }


    /**
     * Adds a new skill to a Pokémon.
     * @param pokemonId the ID of the Pokémon
     * @param skillName the name of the skill
     * @param type the type of the skill (attack or defense)
     * @param damageLevel the damage level of the skill
     * @return the newly created Skill object
     */
    @Transactional
    public Skill addSkillToPokemon(Long pokemonId, String skillName, String type, int damageLevel) {
        Pokemon pokemon = pokemonRepository.findById(pokemonId)
                .orElseThrow(() -> new PokemonNotFoundException("Pokemon with ID " + pokemonId + " not found."));
        
        Skill skill = new Skill(skillName, type, damageLevel, pokemon);
        return skillRepository.save(skill);
    }

    /**
     * Removes a skill from the database.
     * @param skillId the ID of the skill to be removed
     */
    @Transactional
    public void removeSkill(Long skillId) {
        if (!skillRepository.existsById(skillId)) {
            throw new ResourceNotFoundException("Skill with ID " + skillId + " not found.");
        }
        skillRepository.deleteById(skillId);
    }

}