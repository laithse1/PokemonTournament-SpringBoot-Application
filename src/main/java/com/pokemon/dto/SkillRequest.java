package com.pokemon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SkillRequest {

    @NotNull(message = "Pokemon ID cannot be null")
    private Long pokemonId;

    @NotBlank(message = "Skill name cannot be blank")
    private String skillName;

    @NotBlank(message = "Skill type cannot be blank")
    private String type;

    @Min(value = 0, message = "Damage level must be zero or greater")
    private int damageLevel;

    // Default constructor
    public SkillRequest() {
    }

    // Parameterized constructor
    public SkillRequest(Long pokemonId, String skillName, String type, int damageLevel) {
        this.pokemonId = pokemonId;
        this.skillName = skillName;
        this.type = type;
        this.damageLevel = damageLevel;
    }

    // Getters and Setters
    public Long getPokemonId() {
        return pokemonId;
    }

    public void setPokemonId(Long pokemonId) {
        this.pokemonId = pokemonId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getDamageLevel() {
        return damageLevel;
    }

    public void setDamageLevel(int damageLevel) {
        this.damageLevel = damageLevel;
    }
}
