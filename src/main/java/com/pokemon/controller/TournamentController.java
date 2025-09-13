package com.pokemon.controller;

import com.pokemon.dto.PokemonDTO;
import com.pokemon.dto.TournamentDTO;
import com.pokemon.dto.TournamentRequest;
import com.pokemon.entity.Tournament;
import com.pokemon.service.PokemonService;
import com.pokemon.service.TournamentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tournament")
@Validated
public class TournamentController {
    private final TournamentService tournamentService;
    private final PokemonService pokemonService;
    
    private static final Logger logger = LoggerFactory.getLogger(TournamentController.class);

    public TournamentController(TournamentService tournamentService, PokemonService pokemonService) {
        this.tournamentService = tournamentService;
        this.pokemonService = pokemonService;
    }

    @PostMapping
    public ResponseEntity<?> createTournament(@Valid @RequestBody TournamentRequest request) {
        logger.info("Received tournament creation request: {}", request);

        try {
            // Create the tournament
            Tournament tournament = tournamentService.createTournament(request.getName(), request.getPokemonIds());

            // Convert participants to DTOs
            List<PokemonDTO> participantsDTO = tournament.getParticipants() != null 
                ? pokemonService.convertToDTOList(tournament.getParticipants()) 
                : new ArrayList<>();

            // Convert winner to DTO
            PokemonDTO winnerDTO = tournament.getWinner() != null 
                ? pokemonService.convertToDTO(tournament.getWinner()) 
                : null;

            // Build the response DTO
            TournamentDTO responseDTO = new TournamentDTO(
                tournament.getId(),
                tournament.getName(),
                participantsDTO,
                winnerDTO
            );

            logger.info("Tournament successfully created: {}", responseDTO);
            return ResponseEntity.ok(tournament);

        } catch (IllegalArgumentException e) {
            // Log the error and return a bad request response
            logger.error("Error creating tournament: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            // Log unexpected errors
            logger.error("Unexpected error occurred while creating tournament", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error occurred.");
        }
    }



    @GetMapping("/{tournamentId}")
    public ResponseEntity<TournamentDTO> getTournament(@PathVariable @NotNull @Min(1) Long tournamentId) {
        try {
            // Fetch the tournament from the service
            Tournament tournament = tournamentService.getTournamentEntity(tournamentId);

            // Convert participants and winner to DTOs
            List<PokemonDTO> participantsDTO = pokemonService.convertToDTOList(tournament.getParticipants());
            PokemonDTO winnerDTO = tournament.getWinner() != null
                    ? pokemonService.convertToDTO(tournament.getWinner())
                    : null;

            // Construct the response DTO
            TournamentDTO responseDTO = new TournamentDTO(
                    tournament.getId(),
                    tournament.getName(),
                    participantsDTO,
                    winnerDTO
            );

            // Return the response
            return ResponseEntity.ok(responseDTO);
        } catch (IllegalArgumentException e) {
            // Return a proper error message in case of bad input or not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new TournamentDTO("Error: Tournament not found. " + e.getMessage()));
        } catch (Exception e) {
            // Handle unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new TournamentDTO("Error: An unexpected error occurred. " + e.getMessage()));
        }
    }


    @GetMapping
    public ResponseEntity<List<TournamentDTO>> getAllTournaments() {
        List<Tournament> tournaments = tournamentService.getAllTournaments();
        List<TournamentDTO> tournamentDTOs = new ArrayList<>();

        for (Tournament tournament : tournaments) {
            List<PokemonDTO> participantsDTO = pokemonService.convertToDTOList(tournament.getParticipants());
            PokemonDTO winnerDTO = tournament.getWinner() != null
                    ? pokemonService.convertToDTO(tournament.getWinner())
                    : null;

            tournamentDTOs.add(new TournamentDTO(
                    tournament.getId(),
                    tournament.getName(),
                    participantsDTO,
                    winnerDTO
            ));
        }

        return ResponseEntity.ok(tournamentDTOs);
    }
}
