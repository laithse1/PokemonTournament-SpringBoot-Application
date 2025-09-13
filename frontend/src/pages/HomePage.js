import React, { useState } from 'react';
import PokemonList from '../components/PokemonList';
import PokemonDetail from '../components/PokemonDetail';
import '../styles/HomePage.css';  // Import additional styles for HomePage
import PokemonCard from '../components/PokemonCard';

const HomePage = () => {
  const [selectedPokemon, setSelectedPokemon] = useState({
    id: 0,
    name: "Select a Pokémon",
    maxHp: 100,
    currentHp: 100,
    attack: 0,
    defense: 0,
    specialAttack: 0,
    specialDefense: 0,
    speed: 0,
  });

  const [hasSelectedPokemon, setHasSelectedPokemon] = useState(false);

  const handleSelectPokemon = (pokemon) => {
    setSelectedPokemon(pokemon);
    setHasSelectedPokemon(true);
  };

  return (
    <div className="home-page">
      <h2>Welcome to the Poke-Dome!</h2>
      {!hasSelectedPokemon && (
        <p className="instruction">
          Please select a Pokémon from the list below to see its details.
        </p>
      )}
      <div className="content-container">
        <PokemonList onSelectPokemon={handleSelectPokemon} />
        {/*<PokemonDetail*/}
        {/*  pokemon={selectedPokemon}*/}
        {/*  onHpUpdate={(hp) =>*/}
        {/*    setSelectedPokemon((prev) => ({ ...prev, currentHp: hp }))*/}
        {/*  }*/}
        {/*/>*/}
        
        <PokemonCard pokemon={selectedPokemon}
          onHpUpdate={(hp) =>
            setSelectedPokemon((prev) => ({ ...prev, currentHp: hp }))
          } />
      </div>
    </div>
  );
};

export default HomePage;
