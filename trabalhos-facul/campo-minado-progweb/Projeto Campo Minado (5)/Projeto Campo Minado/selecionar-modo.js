// Captura os botões de modo
const classicModeBtn = document.getElementById('classic-mode-btn');
const rivotrilModeBtn = document.getElementById('rivotril-mode-btn');

// Adiciona o comportamento de clique para o botão do Modo Clássico
classicModeBtn.addEventListener('click', function() {
    // Armazena a modalidade no localStorage ou sessionStorage
    localStorage.setItem('selectedMode', 'classic');

    // Redireciona para a tela de jogo
    window.location.href = 'indexClassic.html';
});

// Adiciona o comportamento de clique para o botão do Modo Rivotril
rivotrilModeBtn.addEventListener('click', function() {
    // Armazena a modalidade no localStorage ou sessionStorage
    localStorage.setItem('selectedMode', 'rivotril');

    // Redireciona para a tela de jogo
    window.location.href = 'index.html';
});
