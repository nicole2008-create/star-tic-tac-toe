import java.util.Scanner;

public class StarTicTacToe {
    private static final char EMPTY = '*';
    private static final char[][] board = new char[3][3];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initBoard();
        char currentPlayer = 'X';
        boolean gameEnded = false;

        System.out.println("=== Star Tic-Tac-Toe ===");
        System.out.println("Enter row and column (1 to 3), e.g., '1 2'.");

        while (!gameEnded) {
            printBoard();
            System.out.print("Player " + currentPlayer + ", enter row and col: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter two numbers from 1 to 3.");
                scanner.next();
                continue;
            }
            int row = scanner.nextInt() - 1;

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter two numbers from 1 to 3.");
                scanner.next();
                continue;
            }
            int col = scanner.nextInt() - 1;

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Out of bounds! Choose rows and columns between 1 and 3.");
                continue;
            }

            if (board[row][col] != EMPTY) {
                System.out.println("That spot already has '" + board[row][col] + "'. Pick another.");
                continue;
            }

            board[row][col] = currentPlayer;

            if (hasWon(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                gameEnded = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        scanner.close();
    }

    private static void initBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = EMPTY;
            }
        }
    }

    private static void printBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            System.out.println(" " + board[r][0] + " | " + board[r][1] + " | " + board[r][2] + " ");
            if (r < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private static boolean hasWon(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            || (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    private static boolean isBoardFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
}