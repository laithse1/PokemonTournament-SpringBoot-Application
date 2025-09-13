package com.pokemon.util;

import com.pokemon.entity.Pokemon;
import com.pokemon.entity.Skill;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BattleUtils {

    private static final Logger logger = LoggerFactory.getLogger(BattleUtils.class);

    /**
     * Determines whether a Pokémon should attack based on its current HP ratio.
     *
     * @param pokemon the Pokémon to evaluate.
     * @return true if the Pokémon should attack, false otherwise.
     */
    public static boolean shouldAttack(Pokemon pokemon) {
        if (pokemon == null || pokemon.getMaxHp() <= 0) {
            logger.warn("Invalid Pokémon data for attack decision. Pokémon: {}", pokemon);
            return false;
        }

        double hpRatio = (double) pokemon.getCurrentHp() / pokemon.getMaxHp();
        double probability;

        if (hpRatio >= 0.7) {
            probability = 0.8; // 80% chance to attack
        } else if (hpRatio >= 0.3) {
            probability = 0.5; // 50% chance to attack
        } else {
            probability = 0.3; // 30% chance to attack
        }

        boolean shouldAttack = RandomManager.getRandomBoolean(probability);
        logger.info("Pokémon [{} - {}] decided to {} (HP Ratio: {:.2f}, Probability: {:.2f})",
                pokemon.getId(), pokemon.getName(), shouldAttack ? "attack" : "defend", hpRatio, probability);

        return shouldAttack;
    }



    /**
     * Selects an attack skill for the given Pokémon.
     *
     * @param pokemon the Pokémon to select a skill for.
     * @return the selected attack skill.
     */
    public static Skill selectAttackSkill(Pokemon pokemon) {
        List<Skill> attackSkills = pokemon.getSkills().stream()
                .sorted(Comparator.comparingInt(Skill::getDamageLevel).reversed())
                .filter(skill -> "attack".equalsIgnoreCase(skill.getType()))
                .collect(Collectors.toList());

        if (attackSkills.isEmpty()) {
            logger.warn("No attack skills found for Pokémon [{} - {}].", pokemon.getId(), pokemon.getName());
        }

        return getRandomSkill(attackSkills);
    }



    /**
     * Selects a defense skill for the given Pokémon.
     *
     * @param pokemon the Pokémon to select a skill for.
     * @return the selected defense skill.
     */
    public static Skill selectDefenseSkill(Pokemon pokemon) {
        List<Skill> defenseSkills = pokemon.getSkills().stream()
                .filter(skill -> "defense".equalsIgnoreCase(skill.getType()))
                .sorted(Comparator.comparingInt(Skill::getDamageLevel).reversed())
                .collect(Collectors.toList());

        if (defenseSkills.isEmpty()) {
            logger.warn("No defense skills found for Pokémon [{} - {}].", pokemon.getId(), pokemon.getName());
        }

        return getRandomSkill(defenseSkills);
    }



    /**
     * Calculates the damage inflicted by an attack skill considering a defense skill.
     *
     * @param attackSkill  the attacking skill.
     * @param mitigatedDamage the defending skill.
     * @return the calculated damage.
     */
    public static int calculateDamage(Skill attackSkill, int mitigatedDamage) {
        if (attackSkill == null) {
            logger.warn("Attack skill is null. Damage calculation failed.");
            return 0;
        }
        int damage = Math.max(0, attackSkill.getDamageLevel() - mitigatedDamage);
        if(mitigatedDamage == 0) {
            logger.info("Calculated damage: {} (Attack Skill: {})", damage, attackSkill.getName());
        } else {
            logger.info("Calculated damage: {} (Attack Skill: {}). Damage reduced by due to defense move.", damage, attackSkill.getName());
        }

//        logger.info("Calculated damage: {} (Attack Skill: {}, Defense Skill: {})",
//                finalDamage, attackSkill.getName(), defenseSkill != null ? defenseSkill.getName() : "None");
        return damage;
    }

    public static int applyHealingMove(Pokemon pokemonToHeal) {
        int hitPointsToRecover = (int) Math.ceil(pokemonToHeal.getMaxHp() * 0.25);
        pokemonToHeal.setCurrentHp(pokemonToHeal.getCurrentHp() + hitPointsToRecover);
        return hitPointsToRecover;
    }

    /**
     * Validates that a Pokémon has valid skills.
     *
     * @param pokemon the Pokémon to validate.
     */
    private static void validatePokemonSkills(Pokemon pokemon) {
        if (pokemon == null || pokemon.getSkills() == null || pokemon.getSkills().isEmpty()) {
            String errorMessage = String.format("Pokémon [%s] has no valid skills.", 
                    pokemon != null ? pokemon.getName() : "null");
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /**
     * Filters skills by type (e.g., "attack" or "defense").
     *
     * @param pokemon the Pokémon whose skills to filter.
     * @param type    the type of skills to filter.
     * @return a list of skills of the specified type.
     */
    private static List<Skill> filterSkillsByType(Pokemon pokemon, String type) {
        return pokemon.getSkills().stream()
                .filter(skill -> skill.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    /**
     * Selects a random skill from a list of skills for a given Pokémon context.
     *
     * @param skills  the list of skills to select from.
     * @return the selected skill.
     */
    private static Skill getRandomSkill(List<Skill> skills) {
        if (skills == null || skills.isEmpty()) {
            logger.warn("Skill list is null or empty. Defaulting to a no-op skill.");
            return new Skill("No-op", "neutral", 0); // A default no-op skill
        }

        int randomIndex = RandomManager.getRandomInt(skills.size());
        Skill skill = skills.get(randomIndex);
        logger.info("Selected skill: {}", skill.getName());
        return skill;
    }



}
