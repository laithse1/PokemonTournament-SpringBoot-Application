package com.pokemon.service;

import com.pokemon.entity.Battle;
import com.pokemon.entity.Pokemon;
import com.pokemon.entity.Skill;
import com.pokemon.entity.Tournament;
import com.pokemon.exception.PokemonValidationException;
import com.pokemon.repository.PokemonRepository;
import com.pokemon.repository.SkillRepository;
import com.pokemon.repository.TournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final PokemonRepository pokemonRepository;
    private final SkillRepository skillRepository;
    private final BattleService battleService;
    private final PokemonService pokemonService;

    @Autowired
    public TournamentService(TournamentRepository tournamentRepository, 
                             PokemonRepository pokemonRepository, 
                             SkillRepository skillRepository, 
                             BattleService battleService, 
                             PokemonService pokemonService) {
        this.tournamentRepository = tournamentRepository;
        this.pokemonRepository = pokemonRepository;
        this.skillRepository = skillRepository;
        this.battleService = battleService;
        this.pokemonService = pokemonService;
    }

    @Transactional
    public Tournament createTournament(String name, List<Long> pokemonIds) {
        Set<Long> uniquePokemonIds = new HashSet<>(pokemonIds);

        List<Pokemon> participants = uniquePokemonIds.stream()
                .map(this::prepareAndValidatePokemon)
                .collect(Collectors.toList());

        if (participants.size() < 2) {
            throw new IllegalArgumentException("At least 2 participants are required for a tournament.");
        }

        Tournament tournament = new Tournament();
        tournament.setName(name);
        tournament.setParticipants(new HashSet<>(participants));
        StringBuilder tournamentLog = new StringBuilder();
        tournamentLog.append(String.format("Tournament %s starts between the following participants: %s", tournament.getName(), tournament.getParticipants()));

        while (participants.size() > 1) {
            participants = runKnockoutRounds(participants, tournamentLog);
        }

        tournament.setBattleLog(tournamentLog.toString());

        tournament.setWinner(participants.getFirst());
        return tournamentRepository.save(tournament);
    }

    private List<Pokemon> runKnockoutRounds(List<Pokemon> participants, StringBuilder tournamentLog) {
        List<Pokemon> nextRoundParticipants = new ArrayList<>();

        for (int i = 0; i < participants.size() - 1; i += 2) {
            Pokemon pokemon1 = participants.get(i);
            Pokemon pokemon2 = participants.get(i + 1);

            Battle battle = battleService.performBattle(pokemon1.getId(), pokemon2.getId());
            tournamentLog.append(battle.getBattleLog()).append("\n");
            Pokemon winner = battle.getWinner();

            nextRoundParticipants.add(winner);
        }

        if (participants.size() % 2 == 1) {
            nextRoundParticipants.add(participants.getLast());
        }

        return nextRoundParticipants;
    }

    private Pokemon prepareAndValidatePokemon(Long pokemonId) {
        Pokemon pokemon = pokemonRepository.findById(pokemonId)
                .orElseThrow(() -> new PokemonValidationException("Pokemon with ID " + pokemonId + " not found."));

        if (pokemon.getCurrentHp() <= 0) {
            pokemon.setCurrentHp(pokemon.getMaxHp());
            pokemonRepository.save(pokemon);
        }

        List<Skill> skills = skillRepository.findByPokemonId(pokemonId);
        if (skills.isEmpty()) {
            throw new PokemonValidationException("Pokemon " + pokemon.getName() + " has no skills and cannot participate in the tournament.");
        }

        pokemon.setSkills(skills);
        return pokemon;
    }

    public Tournament getTournamentEntity(Long tournamentId) {
        return tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new IllegalArgumentException("Tournament not found"));
    }

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }
}
