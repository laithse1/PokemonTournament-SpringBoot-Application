import React, { useState } from 'react';
import '../styles/PokemonDetail.css'; // Adjusted import path
import { updatePokemonHp, setSeedForPokemon } from '../services/api';

const PokemonDetail = ({ pokemon, onHpUpdate }) => {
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

  return (
    <div className="pokemon-detail">
      <h3>{pokemon.name}</h3>
      <p>HP: {pokemon.currentHp}/{pokemon.maxHp}</p>
      {message && <p>{message}</p>}
      <div>
        <label>New HP:</label>
        <input type="number" value={newHp} onChange={(e) => setNewHp(Number(e.target.value))} />
        <button onClick={handleHpUpdate}>Update HP</button>
      </div>
      <div>
        <label>Seed:</label>
        <input type="number" value={seed} onChange={(e) => setSeed(Number(e.target.value))} />
        <button onClick={handleSetSeed}>Set Seed</button>
      </div>
    </div>
  );
};

export default PokemonDetail;
