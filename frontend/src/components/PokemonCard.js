import React, { useState } from 'react';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import {
    faFire, faLeaf, faBolt, faDroplet, faCircle, faSnowflake, faHandFist,
    faSkullCrossbones, faHillRockslide, faGem, faEye, faBug, faGhost, faDragon, faMoon, faShieldHalved, faWandSparkles
} from '@fortawesome/free-solid-svg-icons';
import '../styles/PokemonCard.css';
import { updatePokemonHp, setSeedForPokemon } from '../services/api';

const PokemonCard = ({ pokemon, onHpUpdate }) => {
    const [newHp, setNewHp] = useState(pokemon.currentHp);
  const [seed, setSeed] = useState('');
  const [message, setMessage] = useState(null);

  const handleHpUpdate = async () => {
    try {
      await updatePokemonHp(pokemon.id, newHp);
      onHpUpdate(newHp);
      setMessage(`HP updated to ${newHp}`);
    } catch (error) {
      setMessage(`Error updating HP: ${error.message}`);
    }
  };

  const handleSetSeed = async () => {
    try {
      await setSeedForPokemon(pokemon.id, seed);
      setMessage(`Seed set to ${seed}`);
    } catch (error) {
      setMessage(`Error setting seed: ${error.message}`);
    }
  };

    // Map Pokémon types to FontAwesome icons
    const typeIcons = {
        Normal: faCircle, Fire: faFire, Water: faDroplet, Electric: faBolt, Grass: faLeaf, Ice: faSnowflake,
        Fighting: faHandFist, Poison: faSkullCrossbones, Ground: faHillRockslide, Psychic: faEye, Bug: faBug,
        Rock: faGem, Ghost: faGhost, Dragon: faDragon, Dark: faMoon, Steel: faShieldHalved, Fairy: faWandSparkles,
    };

    // Split skills into attackSkills and defenseSkills
    // Split skills into attackSkills and defenseSkills
const attackSkills = (pokemon.skills || []).filter(skill => skill.type === 'attack');
const defenseSkills = (pokemon.skills || []).filter(skill => skill.type === 'defense');


return (
  pokemon.id === 0 ? (
    <div className="pokemon-card type-none">
      <div>
          <span style={{textAlign: 'center', display: 'block', fontWeight: 'bold', fontSize: '1.2rem'}}>Select a Pokémon</span>
      </div>
    </div>
  ) : (
      <div className={`pokemon-card type-${(pokemon.type || 'none').toLowerCase()}`}>
      <div className="pokemon-card-icon">
        <FontAwesomeIcon icon={typeIcons[pokemon.type]} size="3x" />
      </div>
      <div className="pokemon-card-header">
        <span className="pokemon-name">{pokemon.name}</span>
        <span className="pokemon-hp">{pokemon.currentHp}/{pokemon.maxHp} HP</span>
      </div>
      <div className="pokemon-card-details">
          <h3>Stats</h3>
          <div className="pokemon-card-stat">
              <div className="stat-row">
                  <span className="stat-name">Attack: </span>
                  <span className="stat-value">{pokemon.attack}</span>
              </div>
              <div className="stat-row">
                  <span className="stat-name">Defense: </span>
                  <span className="stat-value">{pokemon.defense}</span>
              </div>
              <div className="stat-row">
                  <span className="stat-name">Special Attack: </span>
                  <span className="stat-value">{pokemon.specialAttack}</span>
              </div>
              <div className="stat-row">
                  <span className="stat-name">Special Defense: </span>
                  <span className="stat-value">{pokemon.specialDefense}</span>
              </div>
              <div className="stat-row">
                  <span className="stat-name">Speed: </span>
                  <span className="stat-value">{pokemon.speed}</span>
              </div>
              <div className="stat-row">
                    <span className="stat-name">Total Stats: </span>
                    <span className="stat-value">{pokemon.totalStats}</span>
              </div>
          </div>
          <h3>Attack Skills</h3>
          {attackSkills.map((attack, index) => (
              <div key={index} className="pokemon-card-skill">
                  <span className="attack-name">{attack.name}</span>
                  <span className="attack-damage">{attack.damageLevel}</span>
              </div>
          ))}
          <h3>Defense Skills</h3>
          {defenseSkills.map((defense, index) => (
              <div key={index} className="pokemon-card-skill">
                  <span className="defense-name">{defense.name}</span>
                  <span className="defense-damage">{defense.damageLevel}</span>
              </div>
          ))}
      </div>
          <div className="pokemon-card-info">
              <div style={{paddingBottom: '20px'}}>
                  Seed: <span>{pokemon.seed}</span>
              </div>
              {/*<div>*/}
        {/*  Wins: <span>{pokemon.wins}</span>*/}
        {/*</div>*/}
        {/*<div>*/}
        {/*  Losses: <span>{pokemon.losses}</span>*/}
        {/*</div>*/}
        <div className="pokemon-detail">
          <div>
            <label style={{ color: 'black' }}>New HP:</label>
            <input type="number" value={newHp} onChange={(e) => setNewHp(Number(e.target.value))}/>
            <button onClick={handleHpUpdate}>Update HP</button>
          </div>
          <div>
            <label style={{ color: 'black' }}>Seed:</label>
            <input type="number" value={seed} onChange={(e) => setSeed(Number(e.target.value))}/>
            <button onClick={handleSetSeed}>Set Seed</button>
          </div>
        </div>
      </div>
    </div>
  )
);
        };

        export default PokemonCard;
