import axios from 'axios';

// Base API URL
const API_URL = 'http://localhost:8081/api';

// Create a pre-configured Axios client
const apiClient = axios.create({
    baseURL: API_URL,
    timeout: 5000, // Set a timeout to avoid hanging requests
});

// Add a global response interceptor for error handling
apiClient.interceptors.response.use(
    response => response, // Pass through successful responses
    error => {
        const errorMsg = error.response?.data?.message || error.message || 'Unknown error';
        console.error(`API Error: ${errorMsg}`, error.response || error);
        throw new Error(errorMsg); // Re-throw for callers to handle
    }
);

// Fetch all Pokémon
export const getPokemons = async () => {
    try {
        const response = await apiClient.get('/pokemon');
        if (!response.data || !Array.isArray(response.data)) {
            throw new Error('Invalid response format');
        }
        return response.data;
    } catch (error) {
        console.error('Error fetching Pokémon:', error.message);
        throw error;
    }
};


// Update Pokémon HP
export const updatePokemonHp = async (pokemonId, newHp) => {
    try {
        await apiClient.put(`/pokemon/${pokemonId}/hp`, null, { params: { newHp } });
    } catch (error) {
        console.error(`Error updating HP for Pokémon ID ${pokemonId}:`, error.message);
        throw error;
    }
};

// Set a random seed for a Pokémon
export const setSeedForPokemon = async (pokemonId, seed) => {
    try {
        await apiClient.post(`/pokemon/${pokemonId}/seed`, null, { params: { seed } });
    } catch (error) {
        console.error(`Error setting seed for Pokémon ID ${pokemonId}:`, error.message);
        throw error;
    }
};

// Start a Pokémon battle
export const startBattle = async (pokemon1Id, pokemon2Id) => {
    try {
        console.log('Starting battle:', pokemon1Id, pokemon2Id);
        const response = await apiClient.post('/battle', null, {
            params: { pokemon1Id, pokemon2Id },
        });
        console.log('Battle result:', response.data);
        return response.data; // Return battle result
    } catch (error) {
        console.error('Error starting battle:', error.message);
        throw error;
    }
};

// Start a Pokémon tournament
export const startTournament = async (name, pokemonIds) => {
    try {
        const response = await apiClient.post('/tournament', {
            name,
            pokemonIds, // Array of Pokémon IDs
        });
        return response.data; // Return tournament result
    } catch (error) {
        console.error('Error starting tournament:', error.message);
        throw error;
    }
};

// Fetch Pokémon filtered by stat limit
export const getFilteredPokemon = async (statLimit) => {
    try {
        const response = await apiClient.get('/pokemon/filter', { params: { statLimit } });
        return response.data; // Return filtered Pokémon
    } catch (error) {
        console.error('Error fetching filtered Pokémon:', error.message);
        throw error;
    }
};
