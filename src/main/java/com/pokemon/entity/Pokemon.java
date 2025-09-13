package com.pokemon.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

@Entity
@Table(name = "pokemon")
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type;

    private Integer maxHp = 0;        // Default to 0
    private Integer currentHp = 0;    // Default to 0
    private Integer attack = 0;       // Default to 0
    private Integer defense = 0;      // Default to 0
    private Integer specialAttack = 0;// Default to 0
    private Integer specialDefense = 0; // Default to 0
    private Integer speed = 0;        // Default to 0
    private Integer seed;

    //@OneToMany(mappedBy = "pokemon", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "pokemon", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
 
//    @JsonBackReference  // Prevents infinite recursion during serialization
    @JsonProperty("skills")
    private List<Skill> skills;

    @Transient
    private Random random; // For dynamic decision-making
    
    @ManyToMany(mappedBy = "participants")
    private Set<Tournament> tournaments = new HashSet<>();

    // Apply damage
    public void applyDamage(int damage) {
        this.currentHp = Math.max(0, this.currentHp - damage);
    }

    // Calculate total stats
    public int getTotalStats() {
        return getMaxHp() +
                getAttack() +
                getDefense() +
                getSpecialAttack() +
                getSpecialDefense() +
                getSpeed();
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

    public int getMaxHp() {
        return maxHp != null ? maxHp : 0;
    }

    public void setMaxHp(Integer maxHp) {
        this.maxHp = maxHp;
    }

    public int getCurrentHp() {
        return currentHp != null ? currentHp : 0;
    }

    public void setCurrentHp(Integer currentHp) {
        this.currentHp = currentHp;
    }

    public int getAttack() {
        return attack != null ? attack : 0;
    }

    public void setAttack(Integer attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense != null ? defense : 0;
    }

    public void setDefense(Integer defense) {
        this.defense = defense;
    }

    public int getSpecialAttack() {
        return specialAttack != null ? specialAttack : 0;
    }

    public void setSpecialAttack(Integer specialAttack) {
        this.specialAttack = specialAttack;
    }

    public int getSpecialDefense() {
        return specialDefense != null ? specialDefense : 0;
    }

    public void setSpecialDefense(Integer specialDefense) {
        this.specialDefense = specialDefense;
    }

    public int getSpeed() {
        return speed != null ? speed : 0;
    }

    public void setSpeed(Integer speed) {
        this.speed = speed;
    }

    public Integer getSeed() {
        return seed;
    }

    public void setSeed(Integer seed) {
        this.seed = seed;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }


    @Override
public String toString() {
    return "Pokemon{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", type='" + type + '\'' +
            ", maxHp=" + maxHp +
            ", currentHp=" + currentHp +
            ", attack=" + attack +
            ", defense=" + defense +
            ", specialAttack=" + specialAttack +
            ", specialDefense=" + specialDefense +
            ", speed=" + speed +
            ", seed=" + seed +
            ", skills=" + skills +
            ", tournaments=" + tournaments +
            '}';
    }
}
