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

  let grid = Array(9).fill("");
  let currentPlayer = "X";
  let gameOver = false;

  function cellLabel(index, mark) {
    const row = Math.floor(index / 3) + 1;
    const col = (index % 3) + 1;
    return `Row ${row}, Column ${col}, ${mark || "empty"}`;
  }

  function findWinningLine(symbol) {
    return WINNING_LINES.find((line) =>
      line.every((idx) => grid[idx] === symbol)
    );
  }

  function handleCellClick(event) {
    const cell = event.currentTarget;
    const index = Number(cell.dataset.index);

    if (gameOver || grid[index] !== "") {
      return;
    }

    grid[index] = currentPlayer;
    cell.textContent = currentPlayer;
    cell.dataset.mark = currentPlayer;
    cell.setAttribute("aria-label", cellLabel(index, currentPlayer));
    cell.disabled = true;

    const winningLine = findWinningLine(currentPlayer);
    if (winningLine) {
      gameOver = true;
      winningLine.forEach((idx) => cells[idx].classList.add("win"));
      cells.forEach((btn) => {
        btn.disabled = true;
      });
      statusEl.textContent = `Player ${currentPlayer} wins!`;
      return;
    }

    if (grid.every((mark) => mark !== "")) {
      gameOver = true;
      statusEl.textContent = "It's a draw!";
      return;
    }

    currentPlayer = currentPlayer === "X" ? "O" : "X";
    statusEl.textContent = `Player ${currentPlayer}'s turn`;
  }

  function resetGame() {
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

  cells.forEach((cell) => cell.addEventListener("click", handleCellClick));
  resetBtn.addEventListener("click", resetGame);
})();
