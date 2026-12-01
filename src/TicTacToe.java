import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean playAgain = false;

        /*
         * PSEUDOCODE OUTLINE:
         * 1. Loop for the overall game session (playAgain).
         * 2. Clear the board, set player to "X", and reset moveCounter to 0.
         * 3. Loop for individual turns until a win or tie occurs:
         *    a. Display the current board.
         *    b. Loop until the player enters a valid empty cell (1-3 converted to 0-2).
         *    c. Record the move on the board and increment moveCounter.
         *    d. If moveCounter >= 5, check for a win. If win, announce and end game.
         *    e. If moveCounter >= 7, check for a tie. If tie, announce and end game.
         *    f. Toggle player ("X" to "O" or "O" to "X").
         * 4. Ask the users if they want to play again.
         */

        do {
            clearBoard();
            String player = "X";
            int moveCounter = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();
                int rowMove = 0;
                int colMove = 0;
                boolean validMove = false;

                // Get and validate player coordinates
                do {
                    rowMove = SafeInput.getRangedInt(in, "Player " + player + ", enter your row", 1, ROWS) - 1;
                    colMove = SafeInput.getRangedInt(in, "Player " + player + ", enter your col", 1, COLS) - 1;

                    if (isValidMove(rowMove, colMove)) {
                        validMove = true;
                    } else {
                        System.out.println("That space is already taken! Try again.");
                    }
                } while (!validMove);

                // Record move and update counter
                board[rowMove][colMove] = player;
                moveCounter++;

                // Check for win (earliest possible win is move 5)
                if (moveCounter >= 5 && isWin(player)) {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                }
                // Check for tie (earliest possible blocked tie is move 7)
                else if (moveCounter >= 7 && isTie()) {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                }
                // Switch player if game continues
                else {
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    // Sets all the board elements to a space
    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    // Shows the Tic Tac Toe board
    private static void display() {
        System.out.println();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c] + " ");
                if (c < COLS - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (r < ROWS - 1) {
                System.out.println("---+---+---");
            }
        }
    }

    // Returns true if there is a space at the given proposed move coordinates
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    // Checks to see if there is a win state on the current board for the specified player
    private static boolean isWin(String player) {
        return isColWin(player) || isRowWin(player) || isDiagnalWin(player);
    }

    // Checks for a col win for specified player
    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            boolean colWin = true;
            for (int r = 0; r < ROWS; r++) {
                if (!board[r][c].equals(player)) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) {
                return true;
            }
        }
        return false;
    }

    // Checks for a row win for specified player
    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            boolean rowWin = true;
            for (int c = 0; c < COLS; c++) {
                if (!board[r][c].equals(player)) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) {
                return true;
            }
        }
        return false;
    }

    // Checks for a diagonal win for the specified player
    private static boolean isDiagnalWin(String player) {
        boolean diag1 = true;
        boolean diag2 = true;

        for (int i = 0; i < ROWS; i++) {
            if (!board[i][i].equals(player)) {
                diag1 = false;
            }
            if (!board[i][COLS - 1 - i].equals(player)) {
                diag2 = false;
            }
        }
        return diag1 || diag2;
    }

    // Checks for a tie condition: all spaces filled OR both X and O in every win vector
    private static boolean isTie() {
        // Check all rows for both X and O
        for (int r = 0; r < ROWS; r++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals("X")) hasX = true;
                if (board[r][c].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }

        // Check all columns for both X and O
        for (int c = 0; c < COLS; c++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int r = 0; r < ROWS; r++) {
                if (board[r][c].equals("X")) hasX = true;
                if (board[r][c].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }

        // Check main diagonal (top-left to bottom-right)
        boolean diag1X = false;
        boolean diag1O = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][i].equals("X")) diag1X = true;
            if (board[i][i].equals("O")) diag1O = true;
        }
        if (!(diag1X && diag1O)) return false;

        // Check anti-diagonal (top-right to bottom-left)
        boolean diag2X = false;
        boolean diag2O = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][COLS - 1 - i].equals("X")) diag2X = true;
            if (board[i][COLS - 1 - i].equals("O")) diag2O = true;
        }
        if (!(diag2X && diag2O)) return false;

        return true;
    }
}

