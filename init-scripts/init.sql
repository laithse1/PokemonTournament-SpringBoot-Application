-- COPY type (name, weaknesses, resistances, immunities)
--     FROM '/data/type.csv'
--     DELIMITER ','
--     CSV HEADER;
--
COPY pokemon (id,name,type,max_hp,current_hp,attack,defense,special_attack,special_defense,speed,seed)
    FROM '/data/pokemon.csv'
    DELIMITER ','
    CSV HEADER;

COPY skills (id, name, type, damage_level, pokemon_id)
    FROM '/data/skills.csv'
    DELIMITER ','
    CSV HEADER;

