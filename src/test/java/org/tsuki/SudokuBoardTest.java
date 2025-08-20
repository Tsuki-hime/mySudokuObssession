package org.tsuki;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SudokuBoardTest {

    @Test
    public void nullString() {
        SudokuBoard testBoard = new SudokuBoard();
        NullPointerException ex = assertThrows(NullPointerException.class, () -> testBoard.checkInput(null));
        assertEquals("Input is null, try again.", ex.getMessage());
    }

    @Test
    public void emptyString() {
        SudokuBoard testBoard = new SudokuBoard();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> testBoard.checkInput(""));
        assertEquals("Row must be 9 digits; digits 1–9 may appear at most once each (0 may repeat).", ex.getMessage());
    }

    @Test
    public void wrongCharacters(){
        SudokuBoard testBoard = new SudokuBoard();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> testBoard.checkInput("hddie23507  20385"));
        assertEquals("Only digits, spaces, and dots are allowed.", ex.getMessage());
    }

    @Test
    public void duplicateNumbers(){
        SudokuBoard testBoard = new SudokuBoard();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> testBoard.checkInput("55"));
        assertEquals("Row must be 9 digits; digits 1–9 may appear at most once each (0 may repeat).", ex.getMessage());
    }

    @Test
    public void inputTooShort(){
        SudokuBoard testBoard = new SudokuBoard();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> testBoard.checkInput("12345678  000000"));
        assertEquals("Row must be 9 digits; digits 1–9 may appear at most once each (0 may repeat).", ex.getMessage());
    }

    @Test
    public void onlyZerosAndDots(){
        SudokuBoard testBoard = new SudokuBoard();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> testBoard.checkInput("0.0.0.0.0.0"));
        assertEquals("Row must be 9 digits; digits 1–9 may appear at most once each (0 may repeat).", ex.getMessage());
    }


}