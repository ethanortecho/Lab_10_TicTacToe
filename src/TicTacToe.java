import java.util.Scanner;

public class TicTacToe {

    // Class-level variables accessible by all methods
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        boolean playAgain = true;

        // Main game loop - allows players to play multiple games
        while(playAgain) {
            // Game initialization
            clearBoard();
            String currentPlayer = "X";  // X always goes first
            int moveCount = 0;
            boolean gameOver = false;

            System.out.println("\nWelcome to Tic Tac Toe!");

            // Main turn loop
            while(!gameOver) {
                // Display the current board
                display();

                // Get and validate player move
                System.out.println("\nPlayer " + currentPlayer + "'s turn");
                int rowMove;
                int colMove;

                // Loop until we get a valid move
                do {
                    rowMove = SafeInput.getRangedInt(console, "Enter row (1-3)", 1, 3);
                    colMove = SafeInput.getRangedInt(console, "Enter column (1-3)", 1, 3);

                    // Convert from 1-3 to 0-2 (array indices)
                    rowMove--;
                    colMove--;

                    if(!isValidMove(rowMove, colMove)) {
                        System.out.println("That space is already taken! Try again.");
                    }
                } while(!isValidMove(rowMove, colMove));

                // Record the valid move on the board
                board[rowMove][colMove] = currentPlayer;
                moveCount++;

                // Check for win (only possible after move 5)
                if(moveCount >= 5) {
                    if(isWin(currentPlayer)) {
                        display();
                        System.out.println("\nPlayer " + currentPlayer + " wins!");
                        gameOver = true;
                    }
                }

                // Check for tie (only possible after move 7 when board is getting full)
                if(!gameOver && moveCount >= 7) {
                    if(isTie()) {
                        display();
                        System.out.println("\nIt's a tie game!");
                        gameOver = true;
                    }
                }

                // Toggle player (X becomes O, O becomes X)
                if(!gameOver) {
                    if(currentPlayer.equals("X")) {
                        currentPlayer = "O";
                    } else {
                        currentPlayer = "X";
                    }
                }
            }

            // Ask if players want to play again
            playAgain = SafeInput.getYNConfirm(console, "Do you want to play again?");
        }

        System.out.println("\nThanks for playing!");
        console.close();
    }

    /**
     * Clears the board by setting all spaces to " "
     */
    private static void clearBoard() {
        for(int row = 0; row < ROWS; row++) {
            for(int col = 0; col < COLS; col++) {
                board[row][col] = " ";
            }
        }
    }

    /**
     * Displays the current board state in a nice format
     */
    private static void display() {
        System.out.println("\n");
        for(int row = 0; row < ROWS; row++) {
            // Print row content
            System.out.print(" ");
            for(int col = 0; col < COLS; col++) {
                System.out.print(board[row][col]);
                if(col < COLS - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            // Print separator line between rows
            if(row < ROWS - 1) {
                System.out.println("-----------");
            }
        }
        System.out.println();
    }

    /**
     * Checks if a proposed move is valid (space is empty)
     * @param row The row index (0-2)
     * @param col The column index (0-2)
     * @return true if the space is empty, false otherwise
     */
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    /**
     * Checks if the specified player has won the game
     * @param player The player to check ("X" or "O")
     * @return true if the player has won, false otherwise
     */
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    /**
     * Checks for a row win for the specified player
     * @param player The player to check ("X" or "O")
     * @return true if the player has three in a row horizontally
     */
    private static boolean isRowWin(String player) {
        for(int row = 0; row < ROWS; row++) {
            if(board[row][0].equals(player) &&
               board[row][1].equals(player) &&
               board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for a column win for the specified player
     * @param player The player to check ("X" or "O")
     * @return true if the player has three in a row vertically
     */
    private static boolean isColWin(String player) {
        for(int col = 0; col < COLS; col++) {
            if(board[0][col].equals(player) &&
               board[1][col].equals(player) &&
               board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for a diagonal win for the specified player
     * @param player The player to check ("X" or "O")
     * @return true if the player has three in a row diagonally
     */
    private static boolean isDiagonalWin(String player) {
        // Check top-left to bottom-right diagonal
        if(board[0][0].equals(player) &&
           board[1][1].equals(player) &&
           board[2][2].equals(player)) {
            return true;
        }

        // Check top-right to bottom-left diagonal
        if(board[0][2].equals(player) &&
           board[1][1].equals(player) &&
           board[2][0].equals(player)) {
            return true;
        }

        return false;
    }

    /**
     * Checks if the game is a tie (all spaces filled with no winner)
     * @return true if the board is full and there's no winner
     */
    private static boolean isTie() {
        // Check if all spaces are filled
        for(int row = 0; row < ROWS; row++) {
            for(int col = 0; col < COLS; col++) {
                if(board[row][col].equals(" ")) {
                    return false;  // Found an empty space, not a tie yet
                }
            }
        }
        // All spaces filled, it's a tie
        return true;
    }
}