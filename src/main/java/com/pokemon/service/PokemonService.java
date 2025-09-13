package com.pokemon.service;

import com.pokemon.dto.PokemonDTO;
import com.pokemon.entity.Pokemon;
import com.pokemon.exception.PokemonNotFoundException;
import com.pokemon.repository.PokemonRepository;
import com.pokemon.repository.SkillRepository;
import com.pokemon.util.DTOConverter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PokemonService {
    private final PokemonRepository pokemonRepository;
    private final SkillRepository skillRepository;
    

 // Method to convert a Pokemon to a detailed DTO
    public PokemonDTO convertToDTO(Pokemon pokemon) {
        if (pokemon == null) {
            return null;
        }

        PokemonDTO dto = new PokemonDTO();
        dto.setId(pokemon.getId());
        dto.setName(pokemon.getName());
        dto.setCurrentHp(pokemon.getCurrentHp());
        dto.setMaxHp(pokemon.getMaxHp());
        dto.setAttack(pokemon.getAttack());
        dto.setDefense(pokemon.getDefense());
        dto.setSpecialAttack(pokemon.getSpecialAttack());
        dto.setSpecialDefense(pokemon.getSpecialDefense());
        dto.setSpeed(pokemon.getSpeed());
        dto.setSkills(pokemon.getSkills().stream()
                .map(DTOConverter::toSkillDTO)  // Convert each skill to SkillDTO
                .collect(Collectors.toList())
        );
        return dto;
    }
    
 // Method to convert a Pokemon to a minimal DTO (used for stat limit filtering)
    public PokemonDTO convertToMinimalDTO(Pokemon pokemon) {
        int totalStats = pokemon.getMaxHp(); // Assume total stats are calculated/stored here
        return new PokemonDTO(
            pokemon.getId(),
            pokemon.getName(),
            totalStats
        );
    }

 // Convert a list of Pokemon entities to a list of PokemonDTOs
    public List<PokemonDTO> convertToDTOList(Collection<Pokemon> pokemons) {
        return pokemons.stream()
            .map(this::convertToDTO) // Assuming a method exists for individual conversion
            .collect(Collectors.toList());
    }

    
    public PokemonService(PokemonRepository pokemonRepository, SkillRepository skillRepository) {
        this.pokemonRepository = pokemonRepository;
        this.skillRepository = skillRepository;
    }
    
    public List<Pokemon> getAllPokemon() {
        return pokemonRepository.findAll();
    }
    
    // Method to get a Pokemon by ID, throwing an exception if not found
    public Pokemon getPokemonById(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new PokemonNotFoundException("Pokemon with ID " + id + " not found."));
    }

    public Pokemon getPokemonInfo(String name) {
        return pokemonRepository.findByName(name)
                .orElseThrow(() -> new PokemonNotFoundException("Pokemon with name " + name + " not found."));
    }

    @Transactional
    public void updateHp(Long pokemonId, int newHp) {
        Pokemon pokemon = pokemonRepository.findById(pokemonId)
                .orElseThrow(() -> new PokemonNotFoundException("Pokemon with ID " + pokemonId + " not found."));
        pokemon.setCurrentHp(newHp);
        pokemonRepository.save(pokemon);
    }

    public List<Pokemon> getPokemonByStatLimit(Integer statLimit) {
        return pokemonRepository.findAll().stream()
                .filter(pokemon -> statLimit == null || pokemon.getTotalStats() <= statLimit)
                .collect(Collectors.toList());
    }
}
