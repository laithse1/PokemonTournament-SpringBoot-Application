import React, { useEffect, useState } from 'react';
import '../styles/PokemonList.css'; // Adjusted import path


const PokemonList = ({ onSelectPokemon }) => {
  const [pokemonList, setPokemonList] = useState([]);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(true);

  // Base URL for API
  const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8081/api';

  useEffect(() => {
    const fetchPokemon = async () => {
      try {
        console.log("Fetching Pokémon data...");
        const response = await fetch(`${API_BASE_URL}/pokemon`);
        if (!response.ok) {
          throw new Error(`HTTP error! Status: ${response.status}, Message: ${response.statusText}`);
        }

        const data = await response.json();
        console.log("Fetched Pokémon data:", data);

        if (!Array.isArray(data)) {
          throw new Error('Unexpected response format: Expected an array of Pokémon');
        }

        setPokemonList(data);
      } catch (err) {
        console.error("Error while fetching Pokémon data:", err);
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchPokemon();
  }, [API_BASE_URL]);

  return (
    <div className="pokemon-list">
      <h2>Pokémon Roster</h2>

      {loading && <p>Loading Pokémon...</p>}
      {error && <p style={{ color: 'red' }}>Error: {error}</p>}

      <ul style={{listStyleType: 'none', padding: 0}}>
        {pokemonList.map((pokemon) => (
            <li
                key={pokemon.id}
                onClick={() => onSelectPokemon(pokemon)}
                style={{
                  cursor: 'pointer',
                  padding: '10px 20px',
                  margin: '10px 0',
                  border: '1px solid #ddd',
                  borderRadius: '5px',
                  backgroundColor: '#f9f9f9',
                  fontWeight: 'bold',
                  fontSize: '1.2em',
                  transition: 'background-color 0.3s',
                }}
                onMouseEnter={(e) => e.currentTarget.style.backgroundColor = '#e0e0e0'}
                onMouseLeave={(e) => e.currentTarget.style.backgroundColor = '#f9f9f9'}
            >
              {pokemon.name}
            </li>
        ))}
      </ul>

      {!loading && !error && pokemonList.length === 0 && (
          <p>No Pokémon available. Please check the API or add some Pokémon.</p>
      )}
    </div>
  );
};

export default PokemonList;
