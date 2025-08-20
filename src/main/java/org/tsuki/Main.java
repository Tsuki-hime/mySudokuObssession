package org.tsuki;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        explanation();
        Scanner scanner = new Scanner(System.in);
        SudokuBoard board = new SudokuBoard();
        String validInput = null;

        while (true){
            System.out.print("Enter Sudoku row: ");
            String input = scanner.nextLine();
            try {
                board.checkInput(input);
                validInput = input; // store the successfully validated input - just for sopl - will be put into grid later
                break; // exit loop if no exception thrown
            } catch (Exception ex) {
                System.out.println("❌ " + ex.getMessage());
                System.out.println("Try again.\n");
            }
        }
        System.out.println("✅ You entered: " + validInput);//just to seeeeeee
    }

    private static void explanation() {
        System.out.println("Sudoku Solver");
        System.out.println("To insert a sudoku write first row and press enter, then write next row and press enter.");
        System.out.println("There are checks running in the background, if there is something wrong with what you are inserting, I will tell you.");
        System.out.println("To restart the inserting process press 'r'.");
        System.out.println("To see your sudoku press 's'.");
        System.out.println("To quit press 'q'.");

        System.out.println("Write your first line, instead of empty space use 0.");
        System.out.println("Accepted formats: 1 2 3, 123, 1.2.3 or combination.");
    }
}