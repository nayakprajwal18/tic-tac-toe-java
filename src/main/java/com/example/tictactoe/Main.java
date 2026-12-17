package com.example.tictactoe;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equals("--web")) {
            new WebServer().start();
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Player 1 name (X) [Player 1]: ");
            String nameOne = scanner.nextLine().trim();
            if (nameOne.isEmpty()) {
                nameOne = "Player 1";
            }

            System.out.print("Enter Player 2 name (O) [Player 2]: ");
            String nameTwo = scanner.nextLine().trim();
            if (nameTwo.isEmpty()) {
                nameTwo = "Player 2";
            }

            Player playerOne = new Player(nameOne, 'X');
            Player playerTwo = new Player(nameTwo, 'O');

            Game game = new Game(playerOne, playerTwo, scanner);
            game.start();
        }
    }
}
