import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import HomePage from './pages/HomePage';
import BattlePage from './pages/BattlePage';
import TournamentPage from './pages/TournamentPage';
import PokemonLogo from './img/pokemon_png.png';
import battle_tournament from './img/battle_tournament.png';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <header className="App-header">
          {/* <h1>Pokémon App</h1> */}
          <img src={PokemonLogo} className="pokemon-logo" alt="logo" />
          <img src={battle_tournament} className="battle-tournament-logo" alt="logo" />
          <nav>
            <Link to="/">Home</Link> | <Link to="/battle">Battle</Link> | <Link to="/tournament">Tournament</Link>
          </nav>
        </header>
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/battle" element={<BattlePage />} />
          <Route path="/tournament" element={<TournamentPage />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
