package com.pokemon.dto;

public class SkillDTO {
    private Long id;
    private String name;
    private String type; // "attack" or "defense"
    private int damageLevel;

    // Constructors
    public SkillDTO() {}

    public SkillDTO(Long id, String name, String type, int damageLevel) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.damageLevel = damageLevel;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
