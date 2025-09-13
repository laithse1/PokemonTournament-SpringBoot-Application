package com.pokemon.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class TournamentRequest {

    @NotBlank(message = "Tournament name must not be blank.")
    private String name;

    @NotEmpty(message = "There must be at least one Pokémon ID for the tournament.")
    @Size(min = 2, message = "Tournament must have at least two participants.")
    private List<@NotNull(message = "Each Pokémon ID must not be null.") Long> pokemonIds;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Long> getPokemonIds() {
        return pokemonIds;
    }

    public void setPokemonIds(List<Long> pokemonIds) {
        this.pokemonIds = pokemonIds;
    }

    @Override
    public String toString() {
        return "TournamentRequest{" +
                "name='" + name + '\'' +
                ", pokemonIds=" + pokemonIds +
                '}';
    }
}
