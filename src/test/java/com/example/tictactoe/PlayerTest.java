package com.example.tictactoe;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

    @Test
    void storesNameAndSymbol() {
        Player player = new Player("Alice", 'X');
        assertEquals("Alice", player.getName());
        assertEquals('X', player.getSymbol());
    }
}
