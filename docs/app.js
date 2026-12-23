(() => {
  const WINNING_LINES = [
    [0, 1, 2],
    [3, 4, 5],
    [6, 7, 8],
    [0, 3, 6],
    [1, 4, 7],
    [2, 5, 8],
    [0, 4, 8],
    [2, 4, 6],
  ];

  const cells = Array.from(document.querySelectorAll(".cell"));
  const statusEl = document.getElementById("status");
  const resetBtn = document.getElementById("reset-btn");
  const resetScoresBtn = document.getElementById("reset-scores-btn");
  const modeButtons = Array.from(document.querySelectorAll(".mode-btn"));
  const scoreXEl = document.getElementById("score-x");
  const scoreOEl = document.getElementById("score-o");
  const scoreDrawEl = document.getElementById("score-draw");
  const labelOEl = document.getElementById("label-o");

  let grid = Array(9).fill("");
  let currentPlayer = "X";
  let gameOver = false;
  let mode = "pvp";
  const scores = { X: 0, O: 0, draw: 0 };

  function cellLabel(index, mark) {
    const row = Math.floor(index / 3) + 1;
    const col = (index % 3) + 1;
    return `Row ${row}, Column ${col}, ${mark || "empty"}`;
  }

  function findWinningLine(board, symbol) {
    return WINNING_LINES.find((line) =>
      line.every((idx) => board[idx] === symbol)
    );
  }

  function updateScoreboard() {
    scoreXEl.textContent = String(scores.X);
    scoreOEl.textContent = String(scores.O);
    scoreDrawEl.textContent = String(scores.draw);
  }

  function placeMove(index, symbol) {
    const cell = cells[index];
    grid[index] = symbol;
    cell.textContent = symbol;
    cell.dataset.mark = symbol;
    cell.setAttribute("aria-label", cellLabel(index, symbol));
    cell.disabled = true;

    const winningLine = findWinningLine(grid, symbol);
    if (winningLine) {
      gameOver = true;
      winningLine.forEach((idx) => cells[idx].classList.add("win"));
      cells.forEach((btn) => {
        btn.disabled = true;
      });
      scores[symbol] += 1;
      updateScoreboard();
      const winnerName = mode === "ai" && symbol === "O" ? "AI (O)" : `Player ${symbol}`;
      statusEl.textContent = `${winnerName} wins!`;
      return true;
    }

    if (grid.every((mark) => mark !== "")) {
      gameOver = true;
      scores.draw += 1;
      updateScoreboard();
      statusEl.textContent = "It's a draw!";
      return true;
    }

    return false;
  }

  function minimax(board, depth, isMaximizing) {
    if (findWinningLine(board, "O")) return 10 - depth;
    if (findWinningLine(board, "X")) return depth - 10;
    if (board.every((cell) => cell !== "")) return 0;

    if (isMaximizing) {
      let best = -Infinity;
      for (let i = 0; i < 9; i++) {
        if (board[i] === "") {
          board[i] = "O";
          best = Math.max(best, minimax(board, depth + 1, false));
          board[i] = "";
        }
      }
      return best;
    }

    let best = Infinity;
    for (let i = 0; i < 9; i++) {
      if (board[i] === "") {
        board[i] = "X";
        best = Math.min(best, minimax(board, depth + 1, true));
        board[i] = "";
      }
    }
    return best;
  }

  function bestAiMove() {
    let bestScore = -Infinity;
    let move = -1;
    for (let i = 0; i < 9; i++) {
      if (grid[i] === "") {
        grid[i] = "O";
        const score = minimax(grid, 0, false);
        grid[i] = "";
        if (score > bestScore) {
          bestScore = score;
          move = i;
        }
      }
    }
    return move;
  }

  function handleCellClick(event) {
    const index = Number(event.currentTarget.dataset.index);
    if (gameOver || grid[index] !== "") {
      return;
    }

    const finished = placeMove(index, currentPlayer);
    if (finished) {
      return;
    }

    if (mode === "ai") {
      const aiIndex = bestAiMove();
      if (aiIndex !== -1) {
        const aiFinished = placeMove(aiIndex, "O");
        if (!aiFinished) {
          statusEl.textContent = "Player X's turn";
        }
      }
      return;
    }

    currentPlayer = currentPlayer === "X" ? "O" : "X";
    statusEl.textContent = `Player ${currentPlayer}'s turn`;
  }

  function resetRound() {
    grid = Array(9).fill("");
    currentPlayer = "X";
    gameOver = false;
    statusEl.textContent = "Player X's turn";

    cells.forEach((cell, index) => {
      cell.textContent = "";
      delete cell.dataset.mark;
      cell.classList.remove("win");
      cell.disabled = false;
      cell.setAttribute("aria-label", cellLabel(index, ""));
    });
  }

  function resetScores() {
    scores.X = 0;
    scores.O = 0;
    scores.draw = 0;
    updateScoreboard();
    resetRound();
  }

  modeButtons.forEach((btn) => {
    btn.addEventListener("click", () => {
      mode = btn.dataset.mode;
      modeButtons.forEach((b) => {
        const active = b === btn;
        b.classList.toggle("active", active);
        b.setAttribute("aria-pressed", String(active));
      });
      labelOEl.textContent = mode === "ai" ? "AI (O)" : "Player O";
      resetScores();
    });
  });

  function handleGridKeydown(event) {
    const index = Number(event.currentTarget.dataset.index);
    const offsets = {
      ArrowRight: 1,
      ArrowLeft: -1,
      ArrowDown: 3,
      ArrowUp: -3,
    };
    const delta = offsets[event.key];
    if (delta === undefined) {
      return;
    }

    event.preventDefault();
    const nextIndex = (index + delta + 9) % 9;
    cells[nextIndex].focus();
  }

  cells.forEach((cell) => {
    cell.addEventListener("click", handleCellClick);
    cell.addEventListener("keydown", handleGridKeydown);
  });
  document.addEventListener("keydown", (event) => {
    if (event.ctrlKey || event.metaKey || event.altKey) {
      return;
    }
    if (event.key.toLowerCase() === "r") {
      resetRound();
      return;
    }
    if (event.key >= "1" && event.key <= "9") {
      const idx = Number(event.key) - 1;
      if (!cells[idx].disabled) {
        cells[idx].click();
      }
    }
  });
  resetBtn.addEventListener("click", resetRound);
  resetScoresBtn.addEventListener("click", resetScores);
})();
