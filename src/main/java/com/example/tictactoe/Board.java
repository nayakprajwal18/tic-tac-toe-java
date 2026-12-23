package com.example.tictactoe;

public class Board {

    private static final int SIZE = 3;
    private static final char EMPTY = ' ';

    private final char[][] grid;

    public Board() {
        this.grid = new char[SIZE][SIZE];
        reset();
    }

    /**
     * Places a player's mark using 1-based row and column numbers (1 to 3).
     * Returns false if the coordinates are out of range or the cell is already occupied.
     */
    public boolean placeMark(int row, int col, char symbol) {
        if (row < 1 || row > SIZE || col < 1 || col > SIZE) {
            return false;
        }
        int r = row - 1;
        int c = col - 1;
        if (grid[r][c] != EMPTY) {
            return false;
        }
        grid[r][c] = symbol;
        return true;
    }

    public char getMark(int row, int col) {
        if (row < 1 || row > SIZE || col < 1 || col > SIZE) {
            return EMPTY;
        }
        return grid[row - 1][col - 1];
    }

    public boolean isFull() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasWinner(char symbol) {
        for (int i = 0; i < SIZE; i++) {
            boolean rowWin = grid[i][0] == symbol && grid[i][1] == symbol && grid[i][2] == symbol;
            boolean colWin = grid[0][i] == symbol && grid[1][i] == symbol && grid[2][i] == symbol;
            if (rowWin || colWin) {
                return true;
            }
        }

        boolean mainDiagonal = grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol;
        boolean antiDiagonal = grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol;
        return mainDiagonal || antiDiagonal;
    }

    public void reset() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = EMPTY;
            }
        }
    }

    public void print() {
        System.out.println();
        System.out.println("    1   2   3");
        for (int r = 0; r < SIZE; r++) {
            System.out.printf(" %d  %c | %c | %c %n", r + 1, grid[r][0], grid[r][1], grid[r][2]);
            if (r < SIZE - 1) {
                System.out.println("   ---+---+---");
            }
        }
        System.out.println();
    }
}
