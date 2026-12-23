import java.util.Scanner;
public class TicTacToe {
    public static void main(String[] args) {
        System.out.println("\n*** TIC TAC TOE GAME ***");
        Scanner sc = new Scanner(System.in);
        char board[][] = new char[3][3];
        char player = 'X';
        boolean gameOver = false;
        int moves = 0;
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[row].length; col++){
                board[row][col] = ' ';
            }
        }
        while(!gameOver){
            printBoard(board);
            System.out.print("Player " + player + " enter: ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if(row < 0 || row > 2 || col < 0 || col > 2){
                System.out.println("Invalid position! Enter values between 0 and 2");
                continue;
            }

            if(board[row][col] == ' '){
                board[row][col] = player; // place the element
                moves ++;
                gameOver = haveWon(board, player);
                if(gameOver){
                    printBoard(board);
                    System.out.println("Player " + player + " has won");
                }
                else if(moves == 9){
                    printBoard(board);
                    System.out.println("It's a tie!");
                    break;
                }
                else{
                    player = (player == 'X') ? 'O' : 'X';
                }
            }
            else{
                System.out.println("Spot already taken! Try again.");
            }
        }
        printBoard(board);
        sc.close();
    }
    static void printBoard(char[][] board){
        System.out.println();
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[row].length; col++){
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
        }
     }
     static boolean haveWon(char board[][], char player){
        // check the rows
        for(int row = 0; row < board.length; row++){
           if(board[row][0] == player && board[row][1] == player && board[row][2] == player){
            return true;
           }
        }

        // check for column
            for(int col = 0; col < board.length; col++){
                if(board[0][col] == player && board[1][col] == player && board[2][col] == player){
                return true;
            }
        }
        // check for diagonal
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
         return true;
     }

     // checking for anti-diagonal
     if(board[0][2] == player && board[1][1] == player && board[2][0] == player){
        return true;
     }
     return false;
    }
}