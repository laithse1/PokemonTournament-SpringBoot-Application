package com.pokemon.entity;

import com.pokemon.security.EncryptionConverter;
import jakarta.persistence.*;

@Entity
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @Convert(converter = EncryptionConverter.class)
    private String username;

    @Column(nullable = false)
    @Convert(converter = EncryptionConverter.class)
    private String wins;

    @Column(nullable = false)
    @Convert(converter = EncryptionConverter.class)
    private String losses;

    // Constructors
    public UserData() {}

    public UserData(String username, String wins, String losses) {
        this.username = username;
        this.wins = wins;
        this.losses = losses;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWins() {
        return wins;
    }

    public void setWins(String wins) {
        this.wins = wins;
    }

    public String getLosses() {
        return losses;
    }

    public void setLosses(String losses) {
        this.losses = losses;
    }
}
