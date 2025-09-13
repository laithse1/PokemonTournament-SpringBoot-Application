package com.pokemon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "battle")
public class Battle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pokemon1_id", nullable = false)
    private Pokemon pokemon1;

    @ManyToOne
    @JoinColumn(name = "pokemon2_id", nullable = false)
    private Pokemon pokemon2;

    @ManyToOne
    @JoinColumn(name = "winner_id")
    private Pokemon winner;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "battle_log", columnDefinition = "TEXT")
    private String battleLog; // Stores battle logs as text

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Pokemon getPokemon1() {
        return pokemon1;
    }

    public void setPokemon1(Pokemon pokemon1) {
        this.pokemon1 = pokemon1;
    }

    public Pokemon getPokemon2() {
        return pokemon2;
    }

    public void setPokemon2(Pokemon pokemon2) {
        this.pokemon2 = pokemon2;
    }

    public Pokemon getWinner() {
        return winner;
    }

    public void setWinner(Pokemon winner) {
        this.winner = winner;
    }

    public String getBattleLog() {
        return battleLog;
    }

    public void setBattleLog(String battleLog) {
        this.battleLog = battleLog;
    }
}
