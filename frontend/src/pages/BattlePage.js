import React, { useState, useEffect } from 'react';
import { getPokemons, startBattle } from '../services/api';
import '../styles/App.css';

const BattlePage = () => {
    const [pokemonList, setPokemonList] = useState([]);
    const [statTotalLimit, setStatTotalLimit] = useState(0);
    const [pokemon1, setPokemon1] = useState(null);
    const [pokemon2, setPokemon2] = useState(null);
    const [battleResult, setBattleResult] = useState(null);
    const [error, setError] = useState(null);

    useEffect(() => {
        const fetchPokemons = async () => {
            try {
                const data = await getPokemons();
                console.log('Fetched Pokémon Data:', data); // Debugging log
                // Assuming each Pokémon object has a totalStats property
                setPokemonList(data);
            } catch (error) {
                console.error('Error fetching Pokémon data:', error);
                setError('Error fetching Pokémon data');
            }
        };
        fetchPokemons();
    }, []);

    const handleBattle = async () => {
        if (pokemon1 && pokemon2 && pokemon1.id !== pokemon2.id) {
            try {
                const result = await startBattle(pokemon1.id, pokemon2.id);
                console.log('Battle Result:', result); // Debugging log
                setBattleResult(result);
            } catch (error) {
                console.error('Error starting battle:', error);
                setError('Error starting battle');
            }
        } else {
            setError('Please select two different Pokémon');
        }
    };

    return (
        <div className="battle-page">
            <h2>Pokémon Battle</h2>
            {error && <p style={{color: 'red'}}>{error}</p>}
            <label>
                Stat Total Limit:
                <span title="The upper threshold on the base stat total (Max HP + Attack + Defense + Special Attack + Special Defense + Speed) of selectable Pokémon. Example: The default value of 0 indicates 'no limit' and all Pokémon can be selected. Setting a limit of 100 will prevent a Pokémon with a base stat total of >=101 to be selected.">
                    &#x2753;
                </span>
            </label>
            <input
                type="number"
                value={statTotalLimit}
                onChange={(e) => setStatTotalLimit(parseInt(e.target.value))}
            />

            <div>
                <label>Select Pokémon 1:</label>
                <select onChange={(e) => setPokemon1(pokemonList.find(p => p.id === parseInt(e.target.value)))}>
                    <option value="">Select</option>
                    {pokemonList.map(pokemon => (
                        <option
                            key={pokemon.id}
                            value={pokemon.id}
                            disabled={statTotalLimit > 0 && pokemon.totalStats > statTotalLimit}
                        >
                            {pokemon.name}
                        </option>
                    ))}
                </select>
            </div>

            <div>
                <label>Select Pokémon 2:</label>
                <select onChange={(e) => setPokemon2(pokemonList.find(p => p.id === parseInt(e.target.value)))}>
                    <option value="">Select</option>
                    {pokemonList.map(pokemon => (
                        <option
                            key={pokemon.id}
                            value={pokemon.id}
                            disabled={statTotalLimit > 0 && pokemon.totalStats > statTotalLimit}
                        >
                            {pokemon.name}
                        </option>
                    ))}
                </select>
            </div>

            <button onClick={handleBattle} className='blue-button'>Start Battle</button>

            {battleResult && (
                <div style={{maxHeight: '200px', overflowY: 'auto'}}>
                    {battleResult.battleLog.split('\n').map((line, index) => (
                        <React.Fragment key={index}>
                            {line}
                            <br/>
                        </React.Fragment>
                    ))}
                </div>
            )}

            {battleResult && (
                <div className="battle-result">
                    <h3>Battle Result</h3>
                    <p>Winner: {battleResult.winner.name}</p>
                </div>
            )}
        </div>
    );
};

export default BattlePage;