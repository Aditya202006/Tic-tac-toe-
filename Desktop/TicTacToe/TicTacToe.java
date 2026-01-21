import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] board = {
                { ' ', ' ', ' ' },
                { ' ', ' ', ' ' },
                { ' ', ' ', ' ' }
        };

        char player = 'X';
        int moves = 0;

        System.out.println("TIC TAC TOE GAME");
        System.out.println("Enter row and column (0 to 2)");

        while (true) {

            System.out.println();
            for (int i = 0; i < 3; i++) {
                System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
                if (i < 2)
                    System.out.println("---+---+---");
            }

            System.out.println("Player " + player + " turn");
            System.out.print("Enter row and column: ");

            int r = sc.nextInt();
            int c = sc.nextInt();

            if (r < 0 || r > 2 || c < 0 || c > 2 || board[r][c] != ' ') {
                System.out.println("Invalid move, try again!");
                continue;
            }

            board[r][c] = player;
            moves++;

            boolean win = false;

            for (int i = 0; i < 3; i++) {
                if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                    win = true;
                }
            }

            for (int j = 0; j < 3; j++) {
                if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                    win = true;
                }
            }

            if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
                win = true;
            }

            if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
                win = true;
            }

            if (win) {
                System.out.println("Player " + player + " wins!");
                break;
            }

            if (moves == 9) {
                System.out.println("Game Draw!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }
}
