package com.pokemon.util;

import com.pokemon.dto.SkillDTO;
import com.pokemon.entity.Skill;

public class DTOConverter {

    /**
     * Converts a Skill entity to a SkillDTO.
     *
     * @param skill the Skill entity.
     * @return the converted SkillDTO.
     */
    public static SkillDTO toSkillDTO(Skill skill) {
        if (skill == null) {
            return null;
        }

        return new SkillDTO(
                skill.getId(),
                skill.getName(),
                skill.getType(),
                skill.getDamageLevel()
        );
    }

}
