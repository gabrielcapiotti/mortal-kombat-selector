// API Configuration
const API_BASE_URL = 'http://localhost:8081/api';

// State
let allCharacters = [];
let characters = [];
let selectedCharacter = null;
let currentFaction = 'all';
let selectedVariants = {}; // Track selected variant for each character

// DOM Elements
const charactersGrid = document.getElementById('charactersGrid');
const characterDetails = document.getElementById('characterDetails');
const loading = document.getElementById('loading');
const factionNav = document.getElementById('factionNav');

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    loadCharacters();
    setupFactionNavigation();
});

// Setup faction navigation
function setupFactionNavigation() {
    const factionTabs = factionNav.querySelectorAll('.faction-tab');
    factionTabs.forEach(tab => {
        tab.addEventListener('click', () => {
            // Update active tab
            factionTabs.forEach(t => t.classList.remove('active'));
            tab.classList.add('active');

            // Filter characters
            currentFaction = tab.dataset.faction;
            filterCharactersByFaction();
        });
    });
}

// Filter characters by faction
function filterCharactersByFaction() {
    if (currentFaction === 'all') {
        characters = allCharacters;
    } else {
        characters = allCharacters.filter(char => char.faction === currentFaction);
    }
    renderCharacters();
}

// Fetch characters from API
async function loadCharacters() {
    try {
        showLoading(true);
        const response = await fetch(`${API_BASE_URL}/characters`);

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        allCharacters = await response.json();
        characters = allCharacters;

        // Initialize selected variants (default to first variant of each character)
        const characterNames = [...new Set(allCharacters.map(c => c.name))];
        characterNames.forEach(name => {
            const variants = allCharacters.filter(c => c.name === name);
            selectedVariants[name] = variants[0];
        });

        renderCharacters();
        showLoading(false);
    } catch (error) {
        console.error('Error loading characters:', error);
        showLoading(false);
        showError(`Failed to load characters. Make sure the backend server is running on port 8081.<br><br>If you just started the server, wait a few seconds and try again.`);
    }
}

// Group characters by name (to show variants)
function groupCharactersByName() {
    const grouped = {};
    characters.forEach(char => {
        if (!grouped[char.name]) {
            grouped[char.name] = [];
        }
        grouped[char.name].push(char);
    });
    return grouped;
}

// Render character cards
function renderCharacters() {
    charactersGrid.innerHTML = '';

    const groupedCharacters = groupCharactersByName();

    Object.keys(groupedCharacters).forEach(characterName => {
        const variants = groupedCharacters[characterName];
        const selectedVariant = selectedVariants[characterName] || variants[0];

        const card = createCharacterCard(selectedVariant, variants);
        charactersGrid.appendChild(card);
    });
}

// Create character card element
function createCharacterCard(character, variants) {
    const card = document.createElement('div');
    card.className = 'character-card';
    card.dataset.id = character.id;
    card.dataset.name = character.name;

    // Create variant selector if multiple variants exist
    let variantSelector = '';
    if (variants.length > 1) {
        variantSelector = `
            <div class="variant-selector">
                ${variants.map((variant, index) => `
                    <button class="variant-btn ${variant.id === character.id ? 'active' : ''}" 
                            data-variant-id="${variant.id}"
                            title="${variant.variant}">
                        ${index + 1}
                    </button>
                `).join('')}
            </div>
        `;
    }

    card.innerHTML = `
        <img src="${character.imageUrl}" alt="${character.name}" class="character-image" 
             onerror="this.src='https://via.placeholder.com/200x200/1a1a1a/ffd700?text=${character.name}'">
        <h3 class="character-name">${character.name}</h3>
        <p class="character-variant">${character.variant || 'Classic'}</p>
        ${variantSelector}
    `;

    // Add click event to card
    card.addEventListener('click', (e) => {
        if (!e.target.classList.contains('variant-btn')) {
            selectCharacter(character);
        }
    });

    // Add click events to variant buttons
    if (variants.length > 1) {
        const variantBtns = card.querySelectorAll('.variant-btn');
        variantBtns.forEach(btn => {
            btn.addEventListener('click', (e) => {
                e.stopPropagation();
                const variantId = parseInt(btn.dataset.variantId);
                const selectedVariant = variants.find(v => v.id === variantId);

                // Update selected variant for this character
                selectedVariants[character.name] = selectedVariant;

                // Re-render characters
                renderCharacters();

                // If this character is currently selected, update details
                if (selectedCharacter && selectedCharacter.name === character.name) {
                    selectCharacter(selectedVariant);
                }
            });
        });
    }

    return card;
}

// Select character
function selectCharacter(character) {
    selectedCharacter = character;

    // Update selected state on cards
    document.querySelectorAll('.character-card').forEach(card => {
        card.classList.remove('selected');
    });

    const selectedCard = document.querySelector(`[data-name="${character.name}"]`);
    if (selectedCard) {
        selectedCard.classList.add('selected');
    }

    // Show character details
    renderCharacterDetails(character);
}

// Render character details panel
function renderCharacterDetails(character) {
    characterDetails.innerHTML = `
        <div class="details-content">
            <img src="${character.imageUrl}" alt="${character.name}" class="details-image"
                 onerror="this.src='https://via.placeholder.com/400x300/1a1a1a/ffd700?text=${character.name}'">
            
            <h2 class="details-name">${character.name}</h2>
            <p class="details-title">${character.title}</p>
            
            <div class="details-variant-badge">
                <span class="variant-label">VARIANT:</span>
                <span class="variant-name">${character.variant || 'Classic'}</span>
            </div>
            
            <div class="details-faction">
                <strong>Faction:</strong> ${character.faction}
            </div>
            
            <p class="details-description">${character.description}</p>
            
            <div class="special-move">
                <div class="special-move-label">Special Move</div>
                <div class="special-move-name">${character.specialMove}</div>
            </div>
            
            <div class="stats-section">
                <h3 class="stats-title">Combat Stats</h3>
                
                <div class="stat-bar">
                    <div class="stat-label">
                        <span>Health</span>
                        <span class="stat-value">${character.health}</span>
                    </div>
                    <div class="stat-progress">
                        <div class="stat-fill" style="width: ${character.health}%"></div>
                    </div>
                </div>
                
                <div class="stat-bar">
                    <div class="stat-label">
                        <span>Attack</span>
                        <span class="stat-value">${character.attack}</span>
                    </div>
                    <div class="stat-progress">
                        <div class="stat-fill" style="width: ${character.attack}%"></div>
                    </div>
                </div>
                
                <div class="stat-bar">
                    <div class="stat-label">
                        <span>Defense</span>
                        <span class="stat-value">${character.defense}</span>
                    </div>
                    <div class="stat-progress">
                        <div class="stat-fill" style="width: ${character.defense}%"></div>
                    </div>
                </div>
                
                <div class="stat-bar">
                    <div class="stat-label">
                        <span>Speed</span>
                        <span class="stat-value">${character.speed}</span>
                    </div>
                    <div class="stat-progress">
                        <div class="stat-fill" style="width: ${character.speed}%"></div>
                    </div>
                </div>
            </div>
            
            <button class="select-button" onclick="confirmSelection()">
                SELECT FIGHTER
            </button>
        </div>
    `;
}

// Confirm character selection
function confirmSelection() {
    if (selectedCharacter) {
        alert(`You have selected ${selectedCharacter.name} (${selectedCharacter.variant})!\n\n"${selectedCharacter.title}"\n\nSpecial Move: ${selectedCharacter.specialMove}`);
        console.log('Selected Character:', selectedCharacter);
    }
}

// Show/hide loading
function showLoading(show) {
    if (show) {
        loading.classList.remove('hidden');
    } else {
        loading.classList.add('hidden');
    }
}

// Show error message
function showError(message) {
    charactersGrid.innerHTML = `
        <div style="grid-column: 1 / -1; text-align: center; padding: 3rem; color: var(--primary-red);">
            <h2 style="font-size: 2rem; margin-bottom: 1rem;">⚠️ Error</h2>
            <p style="font-size: 1.2rem;">${message}</p>
            <button onclick="loadCharacters()" 
                    style="margin-top: 2rem; padding: 1rem 2rem; font-size: 1rem; 
                           background: var(--primary-red); color: white; border: none; 
                           border-radius: 8px; cursor: pointer;">
                Retry
            </button>
        </div>
    `;
}
