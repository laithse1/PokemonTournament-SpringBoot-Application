package com.pokemon.service;

import com.pokemon.entity.Battle;
import com.pokemon.entity.Pokemon;
import com.pokemon.entity.Skill;
import com.pokemon.exception.PokemonNotFoundException;
import com.pokemon.exception.ResourceNotFoundException;
import com.pokemon.repository.BattleRepository;
import com.pokemon.repository.PokemonRepository;

import com.pokemon.util.RandomManager;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import com.pokemon.repository.SkillRepository;

import com.pokemon.util.BattleUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import static com.pokemon.util.BattleUtils.applyHealingMove;

@Service
public class BattleService {
	
	private static final Logger logger = LoggerFactory.getLogger(BattleService.class);

    private final PokemonRepository pokemonRepository;
    private final BattleRepository battleRepository;
    private final SkillRepository skillRepository;

    private final String ATTACK = "attack";
    private final String DEFENSE = "defense";

    

    public BattleService(PokemonRepository pokemonRepository, SkillRepository skillRepository, BattleRepository battleRepository) {
        this.pokemonRepository = pokemonRepository;
        this.skillRepository = skillRepository;
        this.battleRepository = battleRepository;
    }

    public Battle performBattle(Long pokemon1Id, Long pokemon2Id) {
        Pokemon pokemon1 = fetchPokemonById(pokemon1Id);
        Pokemon pokemon2 = fetchPokemonById(pokemon2Id);

        validatePokemonForBattle(pokemon1);
        validatePokemonForBattle(pokemon2);

        logger.info("Pokemon 1 Skills: {}", pokemon1.getSkills());
        logger.info("Pokemon 2 Skills: {}", pokemon2.getSkills());

        Battle battle = new Battle();
        battle.setPokemon1(pokemon1);
        battle.setPokemon2(pokemon2);

        StringBuilder battleLog = new StringBuilder();
        battleLog.append(String.format("Battle starts between %s and %s!%n", pokemon1.getName(), pokemon2.getName()));

        boolean isPokemon1Turn = true;
        Skill previouslyUsedMove = new Skill("firstTurnPlaceHolder", ATTACK, 0);

        // Main battle loop
        while (pokemon1.getCurrentHp() > 0 && pokemon2.getCurrentHp() > 0) {
            Pokemon activePokemon = isPokemon1Turn ? pokemon1 : pokemon2;
            Pokemon passivePokemon = isPokemon1Turn ? pokemon2 : pokemon1;

            boolean shouldAttack = BattleUtils.shouldAttack(activePokemon);
            Skill selectedSkill = shouldAttack
                    ? BattleUtils.selectAttackSkill(activePokemon)
                    : BattleUtils.selectDefenseSkill(activePokemon);


            if(selectedSkill.getType().equals(ATTACK)) {
                int mitigatedDamage = previouslyUsedMove.getType().equals(DEFENSE) ? previouslyUsedMove.getDamageLevel() : 0;
                int damageToApply = BattleUtils.calculateDamage(selectedSkill, mitigatedDamage);
                passivePokemon.applyDamage(damageToApply);
                logger.info("{} attacked with {} for {} damage to {}", activePokemon, selectedSkill, damageToApply, passivePokemon);
                battleLog.append(String.format("%s used %s and dealt %d damage to %s. %s HP: %d%n",
                        activePokemon.getName(), selectedSkill.getName(), damageToApply, passivePokemon.getName(),
                        passivePokemon.getName(), passivePokemon.getCurrentHp()));
            }
            else if(selectedSkill.getType().equals(DEFENSE) && selectedSkill.getDamageLevel() == 0) {
                int hpRecovered = applyHealingMove(activePokemon);
                logger.info("{} used {} to recover {}", activePokemon, selectedSkill, hpRecovered);
                battleLog.append(String.format("%s used %s and recovered %d HP%n", activePokemon.getName(), selectedSkill.getName(), hpRecovered));
            }
            else if(selectedSkill.getType().equals(DEFENSE)) {
                logger.info("{} is attempting to defend with {}", activePokemon, selectedSkill);
                battleLog.append(String.format("%s used %s to defend.%n", activePokemon.getName(), selectedSkill.getName()));
            }
            previouslyUsedMove = selectedSkill;


            isPokemon1Turn = !isPokemon1Turn; // Switch turns
        }

        Pokemon winner = pokemon1.getCurrentHp() > 0 ? pokemon1 : pokemon2;
        battleLog.append(String.format("%s wins the battle!%n", winner.getName()));

        // Log and reset HP after the battle
        
        logger.info("Winner name is: {}", winner.getName());
        logger.info("Winner Info is : {}", winner);
        resetPokemonHp(pokemon1);
        resetPokemonHp(pokemon2);

        battle.setWinner(winner);
        battle.setBattleLog(battleLog.toString());
        return battleRepository.save(battle);
    }

    private Pokemon fetchPokemonById(Long pokemonId) {
        Pokemon pokemon = pokemonRepository.findById(pokemonId)
                .orElseThrow(() -> new PokemonNotFoundException("Pokemon not found with ID: " + pokemonId));
        pokemon.setSkills(skillRepository.findByPokemonId(pokemonId));
        return pokemon;
    }
    
    private void resetPokemonHp(Pokemon pokemon) {
        pokemon.setCurrentHp(pokemon.getMaxHp());
        pokemonRepository.save(pokemon); // Persist changes
    }
    
    private void validatePokemonForBattle(Pokemon pokemon) {
        if (pokemon.getCurrentHp() <= 0) {
            throw new IllegalArgumentException("Pokemon " + pokemon.getName() + " has no health points (HP) left.");
        }
        if (pokemon.getSkills() == null || pokemon.getSkills().isEmpty()) {
            throw new IllegalArgumentException("Pokemon " + pokemon.getName() + " has no skills.");
        }

        boolean hasAttackSkill = pokemon.getSkills().stream()
                .anyMatch(skill -> "attack".equalsIgnoreCase(skill.getType()));
        boolean hasDefenseSkill = pokemon.getSkills().stream()
                .anyMatch(skill -> "defense".equalsIgnoreCase(skill.getType()));

        if (!hasAttackSkill || !hasDefenseSkill) {
            logger.warn("Pokemon {} lacks necessary skills. Adding default no-op skills.", pokemon.getName());

            if (!hasAttackSkill) {
                pokemon.getSkills().add(new Skill("Default Attack", "attack", 10));
            }
            if (!hasDefenseSkill) {
                pokemon.getSkills().add(new Skill("Default Defense", "defense", 5));
            }
        }
    }

    public Battle getBattle(Long battleId) {
        return battleRepository.findById(battleId)
                .orElseThrow(() -> new PokemonNotFoundException("Battle not found with ID: " + battleId));
    }
    
    @Transactional
    public String getBattleLog(Long battleId) {
        Battle battle = battleRepository.findById(battleId).orElseThrow(() -> new ResourceNotFoundException("Battle not found"));
        return battle.getBattleLog(); // Accessing the LOB field within a transaction
    }
}
