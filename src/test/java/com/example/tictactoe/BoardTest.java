package com.example.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void detectsWinningRow() {
        assertTrue(board.placeMark(1, 1, 'X'));
        assertTrue(board.placeMark(1, 2, 'X'));
        assertTrue(board.placeMark(1, 3, 'X'));

        assertTrue(board.hasWinner('X'));
        assertFalse(board.hasWinner('O'));
    }

    @Test
    void detectsWinningColumn() {
        assertTrue(board.placeMark(1, 2, 'O'));
        assertTrue(board.placeMark(2, 2, 'O'));
        assertTrue(board.placeMark(3, 2, 'O'));

        assertTrue(board.hasWinner('O'));
        assertFalse(board.hasWinner('X'));
    }

    @Test
    void detectsWinningMainDiagonal() {
        assertTrue(board.placeMark(1, 1, 'X'));
        assertTrue(board.placeMark(2, 2, 'X'));
        assertTrue(board.placeMark(3, 3, 'X'));

        assertTrue(board.hasWinner('X'));
    }

    @Test
    void detectsWinningAntiDiagonal() {
        assertTrue(board.placeMark(1, 3, 'O'));
        assertTrue(board.placeMark(2, 2, 'O'));
        assertTrue(board.placeMark(3, 1, 'O'));

        assertTrue(board.hasWinner('O'));
    }

    @Test
    void placingOnOccupiedCellFails() {
        assertTrue(board.placeMark(2, 2, 'X'));
        assertFalse(board.placeMark(2, 2, 'O'));
    }

    @Test
    void outOfRangeMoveFails() {
        assertFalse(board.placeMark(0, 1, 'X'));
        assertFalse(board.placeMark(4, 2, 'X'));
        assertFalse(board.placeMark(1, 0, 'O'));
        assertFalse(board.placeMark(2, 4, 'O'));
        assertFalse(board.placeMark(-1, -1, 'X'));
    }

    @Test
    void fullBoardWithNoWinnerIsDraw() {
        // X O X
        // X O O
        // O X X
        board.placeMark(1, 1, 'X');
        board.placeMark(1, 2, 'O');
        board.placeMark(1, 3, 'X');
        board.placeMark(2, 1, 'X');
        board.placeMark(2, 2, 'O');
        board.placeMark(2, 3, 'O');
        board.placeMark(3, 1, 'O');
        board.placeMark(3, 2, 'X');
        board.placeMark(3, 3, 'X');

        assertTrue(board.isFull());
        assertFalse(board.hasWinner('X'));
        assertFalse(board.hasWinner('O'));
    }

    @Test
    void resetClearsBoardAndAllowsNewMoves() {
        assertTrue(board.placeMark(1, 1, 'X'));
        assertTrue(board.placeMark(1, 2, 'X'));
        assertTrue(board.placeMark(1, 3, 'X'));
        assertTrue(board.hasWinner('X'));

        board.reset();

        assertFalse(board.hasWinner('X'));
        assertFalse(board.isFull());
        assertTrue(board.placeMark(1, 1, 'O'));
    }

    @Test
    void getMarkReturnsPlacedSymbolOrSpaceOutOfRange() {
        assertEquals(' ', board.getMark(1, 1));
        assertTrue(board.placeMark(2, 3, 'X'));
        assertEquals('X', board.getMark(2, 3));
        assertEquals(' ', board.getMark(0, 1));
        assertEquals(' ', board.getMark(4, 4));
    }

    @Test
    void emptyAndPartialBoardAreNotFullOrWon() {
        assertFalse(board.isFull());
        assertFalse(board.hasWinner('X'));
        assertFalse(board.hasWinner('O'));

        assertTrue(board.placeMark(1, 1, 'X'));
        assertFalse(board.isFull());
        assertFalse(board.hasWinner('X'));
    }
}
