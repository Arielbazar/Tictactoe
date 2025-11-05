
package projects;


import java.util.*;
public class Projects{
    String player1, player2;
    String[][] board = new String[3][3];
    String currentPlayer = "X";
    Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Projects act4 = new Projects();
        act4.Playername();
        act4.iboard();
        act4.game();
    }
//rename player names
    public void Playername() {
        System.out.print("Input a name for player1 (X): ");
        player1 = in.nextLine();
        System.out.print("Input a name for player2 (O): ");
        player2 = in.nextLine();
    }

// Initialize board
    public void iboard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = "-";
            }
        }
    }
    public void Boardtable() {
        System.out.println("=============");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("=============");
        }
    }

// Check if board is full
    public boolean iboardf() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].equals("-")) {
                    return false;
                }
            }
        }
        return true;
    }

  
    public boolean win() {
  //checks rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(currentPlayer) &&
                board[i][1].equals(currentPlayer) &&
                board[i][2].equals(currentPlayer)) {
                return true;
            }
        }
 //check col
        for (int j = 0; j < 3; j++) {
            if (board[0][j].equals(currentPlayer) &&
                board[1][j].equals(currentPlayer) &&
                board[2][j].equals(currentPlayer)) {
                return true;
            }
        }
//check diagonal
        if (board[0][0].equals(currentPlayer) &&
            board[1][1].equals(currentPlayer) &&
            board[2][2].equals(currentPlayer)) {
            return true;
        }
        if (board[0][2].equals(currentPlayer) &&
            board[1][1].equals(currentPlayer) &&
            board[2][0].equals(currentPlayer)) {
            return true;
        }

        return false;
    }

//loop
    public void game() {
        boolean gameEnded = false;

        while (!gameEnded) {
            Boardtable();
            String currentName = currentPlayer.equals("X") ? player1 : player2;
            System.out.println(currentName + " (" + currentPlayer + ") Enter your move (row and column: 0, 1, or 2): ");

            int row = -1;
            int col = -1;
            boolean validMove = false;

//available move
            while (!validMove) {
                try {
                    System.out.print("Row: ");
                    row = Integer.parseInt(in.nextLine());

                    System.out.print("Col: ");
                    col = Integer.parseInt(in.nextLine());

                    if (row < 0 || row > 2 || col < 0 || col > 2) {
                        System.out.println("This position is outside the board. Please try again.");
                    } else if (!board[row][col].equals("-")) {
                        System.out.println("This spot is taken. Please try again.");
                    } else {
                        validMove = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter integers between 0 and 2.");
                }
            }

 //place the move
            board[row][col] = currentPlayer;

 //check if the player wins
            if (win()) {
                Boardtable();
                System.out.println(currentName + " Wins!");
                gameEnded = true;
            } 
//checks if the game tie
            else if (iboardf()) {
                Boardtable();
                System.out.println("This game is a tie!");
                gameEnded = true;
            } 
//for switch player
            else {
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }
        }

        in.close();
    }
}
