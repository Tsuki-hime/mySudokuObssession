package org.tsuki;

import java.util.regex.Pattern;

public class SudokuBoard {

    private static final Pattern INVALID_CHARS = Pattern.compile("[^0-9 .]"); // anything NOT digit/space/dot
    private static final Pattern SPACES_AND_DOTS = Pattern.compile("[ .]+");  // spaces or dots (one or more)
    private static final Pattern ROW_RULE = Pattern.compile("^(?!.*([1-9]).*\\1)\\d{9}$");  // Digits-only (length 9), with no duplicate 1–9 (0 may repeat)

    private int rowIndex = 0;
    private final Cell[][] grid = new Cell[9][9];

    public SudokuBoard() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    public void checkInput(String input) {
        if (input == null) {
            throw new NullPointerException("Input is null, try again.");
        }
        if (INVALID_CHARS.matcher(input).find()) {
            throw new IllegalArgumentException("Only digits, spaces, and dots are allowed.");
        }
        String normalized = SPACES_AND_DOTS.matcher(input).replaceAll("");
        if (!ROW_RULE.matcher(normalized).matches()) {
            throw new IllegalArgumentException("Row must be 9 digits; digits 1–9 may appear at most once each (0 may repeat).");
        }
        GridInsertor gridInsertor = new GridInsertor();
        gridInsertor.insertIntoGrid(grid, normalized, rowIndex);
        rowIndex++;
    }




    /**
     | digit | bit turned on | decimal value |
     | ----: | ------------- | ------------: |
     |     1 | bit 1         |             2 |
     |     2 | bit 2         |             4 |
     |     3 | bit 3         |             8 |
     |     4 | bit 4         |            16 |
     |     5 | bit 5         |            32 |
     |     6 | bit 6         |            64 |
     |     7 | bit 7         |           128 |
     |     8 | bit 8         |           256 |
     |     9 | bit 9         |           512 |
     */
}
