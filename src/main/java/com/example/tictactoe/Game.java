package com.example.tictactoe;

import java.util.Scanner;

public class Game {

    private final Board board;
    private final Player playerOne;
    private final Player playerTwo;
    private final Scanner scanner;

    public Game(Player playerOne, Player playerTwo, Scanner scanner) {
        this.board = new Board();
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("Welcome to Tic-Tac-Toe!");
        do {
            board.reset();
            playRound();
        } while (askPlayAgain());
        System.out.println("Thanks for playing!");
    }

    private void playRound() {
        Player currentPlayer = playerOne;

        while (true) {
            board.print();
            makeMove(currentPlayer);

            if (board.hasWinner(currentPlayer.getSymbol())) {
                board.print();
                System.out.printf("%s (%c) wins!%n", currentPlayer.getName(), currentPlayer.getSymbol());
                break;
            }

            if (board.isFull()) {
                board.print();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == playerOne) ? playerTwo : playerOne;
        }
    }

    private void makeMove(Player player) {
        while (true) {
            System.out.printf("%s (%c), enter row and column (1-3): ", player.getName(), player.getSymbol());
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");

            if (parts.length != 2) {
                System.out.println("Invalid input. Please enter two numbers separated by a space (e.g. 1 3).");
                continue;
            }

            int row;
            int col;
            try {
                row = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only (e.g. 1 3).");
                continue;
            }

            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Out of range. Row and column must be between 1 and 3.");
                continue;
            }

            // Board.placeMark handles occupied-cell validation.
            if (!board.placeMark(row, col, player.getSymbol())) {
                System.out.println("That cell is already occupied. Please choose another cell.");
                continue;
            }

            break;
        }
    }

    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Play again? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please enter 'y' or 'n'.");
        }
    }
}
