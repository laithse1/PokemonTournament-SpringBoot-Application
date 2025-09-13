import React, { useState, useEffect } from 'react';
import { getPokemons, startTournament } from '../services/api';

const TournamentPage = () => {
    const [pokemonList, setPokemonList] = useState([]);
    const [selectedPokemonIds, setSelectedPokemonIds] = useState([]);
    const [tournamentResult, setTournamentResult] = useState(null);
    const [error, setError] = useState(null);
    const [tournamentName, setTournamentName] = useState('My Tournament');

    useEffect(() => {
        const fetchPokemons = async () => {
            try {
                const data = await getPokemons();
                setPokemonList(data);
            } catch (error) {
                setError('Error fetching Pokémon data');
            }
        };
        fetchPokemons();
    }, []);

    const handleSelectPokemon = (id) => {
        setSelectedPokemonIds((prev) =>
            prev.includes(id) ? prev.filter((pokemonId) => pokemonId !== id) : [...prev, id]
        );
    };

    const handleStartTournament = async () => {
        if (!tournamentName.trim()) {
            setError('Please enter a name for the tournament');
            return;
        }

        if (selectedPokemonIds.length >= 4) {
            try {
                const result = await startTournament(tournamentName, selectedPokemonIds);
                console.log('Tournament Result:', result);
                setTournamentResult(result);
                setError(null); // Clear any existing errors
            } catch (error) {
                setError('Error starting tournament');
            }
        } else {
            setError('Please select at least 4 Pokémon for the tournament');
        }
    };

    return (
        <div className="tournament-page">
            <h2>Pokémon Tournament</h2>
            {error && <p style={{ color: 'red' }}>{error}</p>}

            <h3>Tournament Name</h3>
            <input
                type="text"
                value={tournamentName}
                onChange={(e) => setTournamentName(e.target.value)}
                placeholder="Enter tournament name"
            />

            <h3>Select Pokémon for Tournament</h3>
            <ul>
                {pokemonList.map((pokemon) => (
                    <li key={pokemon.id}>
                        <label>
                            <input
                                type="checkbox"
                                checked={selectedPokemonIds.includes(pokemon.id)}
                                onChange={() => handleSelectPokemon(pokemon.id)}
                            />
                            {pokemon.name} (Total Stats: {pokemon.totalStats})
                        </label>
                    </li>
                ))}
            </ul>

            <button onClick={handleStartTournament}>Start Tournament</button>

            {tournamentResult && (
                <div style={{maxHeight: '200px', overflowY: 'auto'}}>
                    {tournamentResult.battleLog.split('\n').map((line, index) => (
                        <React.Fragment key={index}>
                            {line}
                            <br/>
                        </React.Fragment>
                    ))}
                </div>
            )}

            {tournamentResult && (
                <div className="tournament-result">
                    <h3>Tournament Winner</h3>
                    <p>Winner: {tournamentResult.winner.name}</p>
                </div>
            )}
        </div>
    );
};

export default TournamentPage;
