package com.pokemon.dto;

import java.util.List;

public class TournamentDTO {
    private Long id;
    private String name;
    private List<PokemonDTO> participants;
    private PokemonDTO winner;
    private String message; // Field for error or status messages

    // Default constructor
    public TournamentDTO() {}

    // Constructor for standard TournamentDTO
    public TournamentDTO(Long id, String name, List<PokemonDTO> participants, PokemonDTO winner) {
        this.id = id;
        this.name = name;
        this.participants = participants;
        this.winner = winner;
    }

    // Constructor for message-only responses
    public TournamentDTO(String message) {
        this.message = message;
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

    public List<PokemonDTO> getParticipants() {
        return participants;
    }

    public void setParticipants(List<PokemonDTO> participants) {
        this.participants = participants;
    }

    public PokemonDTO getWinner() {
        return winner;
    }

    public void setWinner(PokemonDTO winner) {
        this.winner = winner;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
