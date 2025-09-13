package com.pokemon.entity;

import com.pokemon.security.EncryptionConverter;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "tournament")
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = EncryptionConverter.class)
    private String name;

    @ManyToMany
    @JoinTable(
        name = "tournament_participants",
        joinColumns = @JoinColumn(name = "tournament_id"),
        inverseJoinColumns = @JoinColumn(name = "participant_id")
    )
    private Set<Pokemon> participants;

    @ManyToOne
    @JoinColumn(name = "winner_id")
    private Pokemon winner;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "battle_log", columnDefinition = "TEXT")
    private String battleLog; // Stores battle logs as text

    // Getters and setters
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

    public Set<Pokemon> getParticipants() {
        return participants;
    }

    public void setParticipants(Set<Pokemon> participants) {
        this.participants = participants;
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