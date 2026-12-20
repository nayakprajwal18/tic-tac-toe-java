# Tic-Tac-Toe (Java 17 + Maven)

A beginner-friendly Tic-Tac-Toe game written in Java 17 (console + built-in `--web` server) and built with Maven and JUnit 5.

**Play online:** https://nayakprajwal18.github.io/tic-tac-toe-java/

## Browser Features

- **2 Players** & **vs AI (Minimax)** modes with live scoreboard
- **Keyboard support**: Arrow keys to move across the 3×3 grid, `Enter`/`Space` to place a mark, and `R` to start a new round
- **Deep-black UI** with cyan/rose accents and winning-line highlights

## How to Build and Run

Make sure you have **Java 17+** and **Maven** installed.

```bash
# Compile the project
mvn compile

# Run unit tests
mvn test

# Run the console game
mvn exec:java

# Run the browser version (opens http://localhost:8080)
mvn exec:java -Dexec.args="--web"
```

## Sample Gameplay Output

```text
Enter Player 1 name (X) [Player 1]: Alice
Enter Player 2 name (O) [Player 2]: Bob
Welcome to Tic-Tac-Toe!

    1   2   3
 1    |   |   
   ---+---+---
 2    |   |   
   ---+---+---
 3    |   |   

Alice (X), enter row and column (1-3): 2 2

    1   2   3
 1    |   |   
   ---+---+---
 2    | X |   
   ---+---+---
 3    |   |   

Bob (O), enter row and column (1-3): 1 1

    1   2   3
 1  O |   |   
   ---+---+---
 2    | X |   
   ---+---+---
 3    |   |   

...

    1   2   3
 1  O | O |   
   ---+---+---
 2    | X |   
   ---+---+---
 3  X |   | X 

Alice (X), enter row and column (1-3): 1 3

    1   2   3
 1  O | O | X 
   ---+---+---
 2    | X |   
   ---+---+---
 3  X |   | X 

Alice (X) wins!
Play again? (y/n): n
Thanks for playing!
```

## Class Design

The project follows single-responsibility object-oriented design in the `com.example.tictactoe` package:

- **`Board`**: Encapsulates the `char[3][3]` grid and game board rules (`placeMark`, `isFull`, `hasWinner`, `reset`, `print`). Validates 1-based coordinates (1–3) and prevents overwriting occupied cells.
- **`Player`**: Immutable model holding a player's `name` and `symbol` (`X` or `O`).
- **`Game`**: Manages the turn loop, reads and validates console input via `Scanner`, switches active players, announces wins or draws, and prompts to play again.
- **`Main`**: Application entry point that collects player names, wires up `Player` and `Game`, and starts the game.

## Future Improvements

- **AI opponent**: Add a computer player using Minimax or heuristic difficulty levels for single-player mode.
- **GUI**: Build a graphical interface using JavaFX or Swing on top of the existing `Board` and `Player` classes.
- **Score tracking**: Track wins, losses, and draws across multiple rounds in a session (or persist stats to a file).

## License

This project is licensed under the [MIT License](LICENSE).
