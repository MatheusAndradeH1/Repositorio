let board = [];
let gridSize = { rows: 0, columns: 0 };
let cheatActive = false; 
let timer; 
let gameOver = false; 
let startTime; 
let score = 0;

// Checando o modo de jogo selecionado no localStorage
const selectedMode = localStorage.getItem('selectedMode');

function updateScore() {
    document.getElementById('score').innerText = score;
}

// Inicializando o grid e gerando o jogo
document.getElementById('start-game').addEventListener('click', startGame);

function startGame() {
    const rows = parseInt(document.getElementById('rows').value);
    const columns = parseInt(document.getElementById('columns').value);
    const bombs = parseInt(document.getElementById('bombs').value);

    // Reiniciar o jogo e limpar o grid
    gameOver = false;
    score = 0; 
    updateScore();
    clearMessage(); // Limpa mensagens anteriores
    clearInterval(timer); // Para qualquer temporizador ativo antes de iniciar o novo
    generateGrid(rows, columns, bombs);

    // Iniciar o contador de tempo
    startTime = Date.now();
    startTimer(); 
}

function generateGrid(rows, columns, bombs) {
    const gridContainer = document.getElementById('grid-container');
    gridContainer.innerHTML = ''; // Limpa o grid anterior
    board = createGrid(rows, columns, bombs); // Salva o grid no board global

    board.forEach(row => {
        const rowDiv = document.createElement('div');
        rowDiv.classList.add('row');
        row.forEach(cell => {
            const cellDiv = document.createElement('div');
            cellDiv.classList.add('cell');
            cellDiv.dataset.row = cell.row;
            cellDiv.dataset.column = cell.column;
            cellDiv.addEventListener('click', () => revealCell(cellDiv, board)); // Ao clicar, revela a célula
            rowDiv.appendChild(cellDiv);
        });
        gridContainer.appendChild(rowDiv);
    });

    gridContainer.addEventListener('contextmenu', function(e) {
        e.preventDefault(); // Previne o menu padrão do botão direito
        if (e.target.classList.contains('cell')) {
            toggleFlag(e.target, board); // Marca com bandeira ao clicar com o botão direito
        }
    });
}

// Função do botão de "Trapaça"
document.getElementById('cheat-button').addEventListener('click', () => {
    if (cheatActive) return; // Previne ativações múltiplas

    cheatActive = true;

    // Revela todas as células temporariamente
    board.forEach(row => {
        row.forEach(cell => {
            if (!cell.revealed) {
                const cellDiv = document.querySelector(`[data-row="${cell.row}"][data-column="${cell.column}"]`);
                if (cell.bomb) {
                    cellDiv.innerHTML = '💣'; // Mostra ícone da bomba
                } else {
                    const bombsAround = countBombsAround(cell.row, cell.column, board);
                    if (bombsAround > 0) {
                        cellDiv.innerHTML = bombsAround; // Mostra número de bombas adjacentes
                    } else {
                        cellDiv.innerHTML = ''; // Célula vazia
                    }
                }
                cellDiv.classList.add('revealed');
            }
        });
    });

    // Re-esconde as células após 3 segundos
    setTimeout(() => {
        board.forEach(row => {
            row.forEach(cell => {
                if (!cell.revealed) {
                    const cellDiv = document.querySelector(`[data-row="${cell.row}"][data-column="${cell.column}"]`);
                    cellDiv.innerHTML = ''; // Limpa o conteúdo
                    cellDiv.classList.remove('revealed'); // Esconde a célula novamente
                }
            });
        });
        cheatActive = false;
    }, 3000);
});


// Função para criar o grid e posicionar as bombas
function createGrid(rows, columns, bombs) {
    const grid = [];
    for (let r = 0; r < rows; r++) {
        const row = [];
        for (let c = 0; c < columns; c++) {
            row.push({ row: r, column: c, bomb: false, revealed: false, flagged: false });
        }
        grid.push(row);
    }

    // Posicionando as bombas
    let bombsPlaced = 0;
    while (bombsPlaced < bombs) {
        const randomRow = Math.floor(Math.random() * rows);
        const randomCol = Math.floor(Math.random() * columns);
        if (!grid[randomRow][randomCol].bomb) {
            grid[randomRow][randomCol].bomb = true;
            bombsPlaced++;
        }
    }
    return grid;
}




// Função para alternar bandeira (botão direito)
function toggleFlag(cell, grid) {
    const row = parseInt(cell.dataset.row);
    const column = parseInt(cell.dataset.column);
    const currentCell = grid[row][column];

    if (currentCell.revealed) {
        return; // Não faz nada se a célula já foi revelada
    }

    if (currentCell.flagged) {
        currentCell.flagged = false; // Remove a bandeira no estado lógico
        cell.classList.remove('flagged'); // Remove a classe 'flagged' visualmente
        cell.innerHTML = ''; // Limpa o ícone da bandeira
    } else {
        currentCell.flagged = true; // Marca a célula como bandeira no estado lógico
        cell.classList.add('flagged'); // Adiciona a classe 'flagged' visualmente
        cell.innerHTML = '🚩'; // Exibe o ícone da bandeira
    }
    
    checkWin(grid); // Verifica se o jogador venceu
}


// Função para iniciar o temporizador do modo Clássico
function startTimer() {
    timer = setInterval(function () {
        const elapsedTime = Math.floor((Date.now() - startTime) / 1000);
        document.getElementById('timer').textContent = elapsedTime;
    }, 1000);
}

// Função para revelar uma célula
function revealCell(cell, grid) {
    if (gameOver) return; // Impede a interação se o jogo acabou

    const row = parseInt(cell.dataset.row);
    const column = parseInt(cell.dataset.column);
    const currentCell = grid[row][column];

    if (currentCell.revealed || currentCell.flagged) {
        return; // Não faz nada se já estiver revelada ou marcada
    }

    currentCell.revealed = true;
    cell.classList.add('revealed');

    if (currentCell.bomb) {
        cell.innerHTML = '💣';
        showMessage('Game Over');
        revealAllBombs(grid);
        clearInterval(timer); // Para o temporizador em caso de derrota
        gameOver = true;
    } else {
        const bombsAround = countBombsAround(row, column, grid);
        if (bombsAround > 0) {
            cell.innerHTML = bombsAround;
        } else {
            revealAdjacentCells(row, column, grid); // Revela células adjacentes
        }
        score += 10; // Adiciona 10 pontos por célula revelada
        updateScore();
        checkWin(grid); // Verifica se o jogador venceu
    }
}

// Função para contar as bombas ao redor de uma célula
function countBombsAround(row, column, grid) {
    const directions = [
        [-1, -1], [-1, 0], [-1, 1],
        [0, -1],         [0, 1],
        [1, -1], [1, 0], [1, 1]
    ];
    let bombCount = 0;
    directions.forEach(direction => {
        const newRow = row + direction[0];
        const newCol = column + direction[1];
        if (grid[newRow] && grid[newRow][newCol] && grid[newRow][newCol].bomb) {
            bombCount++;
        }
    });
    return bombCount;
}

// Função para revelar células adjacentes
function revealAdjacentCells(row, column, grid) {
    const directions = [
        [-1, -1], [-1, 0], [-1, 1],
        [0, -1],         [0, 1],
        [1, -1], [1, 0], [1, 1]
    ];
    directions.forEach(direction => {
        const newRow = row + direction[0];
        const newCol = column + direction[1];
        if (grid[newRow] && grid[newCol]) {
            const adjacentCell = document.querySelector(`[data-row="${newRow}"][data-column="${newCol}"]`);
            revealCell(adjacentCell, grid);
        }
    });
}

// Função para revelar todas as bombas ao perder
function revealAllBombs(grid) {
    grid.forEach(row => {
        row.forEach(cell => {
            if (cell.bomb && !cell.revealed) {
                const cellDiv = document.querySelector(`[data-row="${cell.row}"][data-column="${cell.column}"]`);
                cellDiv.classList.add('revealed');
                cellDiv.innerHTML = '💣';
            }
        });
    });
}

// Função para verificar se o jogador venceu
function checkWin(grid) {
    if (gameOver) return;

    let allNonBombsRevealed = true;
    let allBombsFlagged = true;

    grid.forEach(row => {
        row.forEach(cell => {
            if (!cell.bomb && !cell.revealed) {
                allNonBombsRevealed = false;
            }
            if (cell.bomb && !cell.flagged) {
                allBombsFlagged = false;
            }
        });
    });

    if (allNonBombsRevealed && allBombsFlagged) {
        showMessage('Parabéns! Você venceu o jogo!');
        clearInterval(countdown); // Para o temporizador em caso de vitória
        gameOver = true;
    }
}

function showMessage(message) {
    const messageDiv = document.createElement('div');
    messageDiv.id = 'message';
    messageDiv.textContent = message;

    messageDiv.style.position = 'fixed';
    messageDiv.style.top = '50%';
    messageDiv.style.left = '50%';
    messageDiv.style.transform = 'translate(-50%, -50%)';
    messageDiv.style.padding = '20px';
    messageDiv.style.backgroundColor = 'rgba(0, 0, 0, 0.7)';
    messageDiv.style.color = 'white';
    messageDiv.style.fontSize = '24px';
    messageDiv.style.borderRadius = '10px';
    messageDiv.style.zIndex = '1000';

    const restartButton = document.createElement('button');
    restartButton.textContent = 'Jogar Novamente';
    restartButton.style.marginTop = '10px';
    restartButton.addEventListener('click', () => {
        clearMessage();
        startGame();
    });

    const menuButton = document.createElement('button');
    menuButton.textContent = 'Voltar ao Menu';
    menuButton.style.marginTop = '10px';
    menuButton.style.marginLeft = '10px';
    menuButton.addEventListener('click', () => {
        clearMessage();
        window.location.href = 'menu2.html';
    });

    messageDiv.appendChild(restartButton);
    messageDiv.appendChild(menuButton);

    document.body.appendChild(messageDiv);

    const overlay = document.createElement('div');
    overlay.id = 'overlay';
    overlay.style.position = 'fixed';
    overlay.style.top = '0';
    overlay.style.left = '0';
    overlay.style.width = '100%';
    overlay.style.height = '100%';
    overlay.style.backgroundColor = 'rgba(0, 0, 0, 0.5)';
    overlay.style.zIndex = '999';
    document.body.appendChild(overlay);
}

// Função para limpar a mensagem e o overlay quando o jogo recomeça
function clearMessage() {
    const messageDiv = document.getElementById('message');
    const overlay = document.getElementById('overlay');
    if (messageDiv) {
        messageDiv.remove();
    }
    if (overlay) {
        overlay.remove();
    }
}
