let tabuleiro = ['', '', '', '', '', '', '', '', ''];
let jogadorAtual = 'X';
let jogoAcabou = false;
let jogador1 = '';
let jogador2 = '';

window.onload = function() {
    jogador1 = prompt("Digite o nome do Jogador 1 (X):");
    jogador2 = prompt("Digite o nome do Jogador 2 (O):");
    atualizarVez();
    document.querySelectorAll('td').forEach(celula => {
        celula.addEventListener('click', fazerJogada);
    });
    document.getElementById('resetar').addEventListener('click', reiniciarJogo);
}

function fazerJogada(evento) {
    const index = evento.target.getAttribute('data-index');
    
    if (tabuleiro[index] === '' && !jogoAcabou) {
        tabuleiro[index] = jogadorAtual;
        evento.target.textContent = jogadorAtual;
        if (checarVitoria()) {
            document.getElementById('mensagem').textContent = `${jogadorAtual === 'X' ? jogador1 : jogador2} venceu! 🎉`;
            jogoAcabou = true;
            document.getElementById('resetar').style.display = 'block';
        } else if (tabuleiro.every(celula => celula !== '')) {
            document.getElementById('mensagem').textContent = "Deu empate! 🤝";
            jogoAcabou = true;
            document.getElementById('resetar').style.display = 'block';
        } else {
            jogadorAtual = jogadorAtual === 'X' ? 'O' : 'X';
            atualizarVez();
        }
    }
}

function atualizarVez() {
    document.getElementById('vez').textContent = `É a vez de ${jogadorAtual === 'X' ? jogador1 : jogador2} (${jogadorAtual})`;
}

function checarVitoria() {
    const condicoesVitoria = [
        [0, 1, 2], [3, 4, 5], [6, 7, 8], 
        [0, 3, 6], [1, 4, 7], [2, 5, 8],
        [0, 4, 8], [2, 4, 6]
    ];

    return condicoesVitoria.some(condicao => {
        return condicao.every(index => tabuleiro[index] === jogadorAtual);
    });
}

function reiniciarJogo() {
    tabuleiro = ['', '', '', '', '', '', '', '', ''];
    jogadorAtual = 'X';
    jogoAcabou = false;
    document.getElementById('mensagem').textContent = '';
    document.querySelectorAll('td').forEach(celula => {
        celula.textContent = '';
    });
    document.getElementById('resetar').style.display = 'none';
    atualizarVez();
}
