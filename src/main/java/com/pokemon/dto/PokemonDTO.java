package com.pokemon.dto;

import java.util.List;

public class PokemonDTO {
    private Long id;
    private String name;
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private int specialAttack;
    private int specialDefense;
    private int speed;
    private int totalStats;  // To store total stats for filtered responses
    private List<SkillDTO> skills;

    // No-argument constructor
    public PokemonDTO() {
    }
    
    // Full constructor
    public PokemonDTO(Long id, String name, int maxHp, int currentHp, int attack, int defense, 
                      int specialAttack, int specialDefense, int speed, List<SkillDTO> skills) {
        this.id = id;
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = currentHp;
        this.attack = attack;
        this.defense = defense;
        this.specialAttack = specialAttack;
        this.specialDefense = specialDefense;
        this.speed = speed;
        this.skills = skills;
    }

 // Constructor for full details
    public PokemonDTO(Long id, String name, int maxHp, int currentHp, List<SkillDTO> skills) {
        this.id = id;
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = currentHp;
        this.skills = skills;
    }
    
    // Constructor for filtered Pokemon (id, name, total stats)
    public PokemonDTO(Long id, String name, int totalStats) {
        this.id = id;
        this.name = name;
        this.totalStats = totalStats;
    }

    // Getters and Setters for each field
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

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = currentHp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpecialAttack() {
        return specialAttack;
    }

    public void setSpecialAttack(int specialAttack) {
        this.specialAttack = specialAttack;
    }

    public int getSpecialDefense() {
        return specialDefense;
    }

    public void setSpecialDefense(int specialDefense) {
        this.specialDefense = specialDefense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getTotalStats() {
        return totalStats;
    }

    public void setTotalStats(int totalStats) {
        this.totalStats = totalStats;
    }

    public List<SkillDTO> getSkills() {
        return skills;
    }

    public void setSkills(List<SkillDTO> skills) {
        this.skills = skills;
    }
}
