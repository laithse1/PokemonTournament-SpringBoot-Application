package com.pokemon.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private int damageLevel;
    
    @ManyToOne
    @JoinColumn(name = "pokemon_id", nullable = false)
    @JsonBackReference  // Prevents infinite recursion during serialization
    private Pokemon pokemon;
    

    // Default constructor
    public Skill() {}
    
   // Main constructor
    public Skill(String name, String type, int damageLevel) {
        this.name = name;
        this.type = type;
        this.damageLevel = damageLevel;
    }

    // Constructor with all attributes
    public Skill(String name, String type, int damageLevel, Pokemon pokemon) {
        this.name = name;
        this.type = type;
        this.damageLevel = damageLevel;
        this.pokemon = pokemon;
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

    public Pokemon getPokemon() {
        return pokemon;
    }

    public void setPokemon(Pokemon pokemon) {
        this.pokemon = pokemon;
    }
    
    @Override
    public String toString() {
        return String.format("Skill{name='%s', type='%s', damageLevel=%d}", 
                             name, type, damageLevel);
    }

}
