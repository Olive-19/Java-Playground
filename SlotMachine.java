import java.util.Scanner;
import java.util.Random;
public class SlotMachine {
    public static void main(String[] args) {
        // JAVA SLOT MACHINE
        Scanner sc = new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;
        char playAgain = 'Y';
        String row[];
        System.out.println("***** SLOT MACHINE *****\n");
        System.out.println("Welcome to Java Slots  ");
        System.out.println("Symbols: 🍒 🍉 🍋 ⭐️ 💣");
        while(balance > 0){
            System.out.println("Current Balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = sc.nextInt();
            if(bet > balance){
                System.out.println("INSUFFICIENT FUNDS\n");
                continue;
            }
            else if(bet <= 0){
                System.out.println("Bet must be greater than 0\n");
                continue;
            }
            else{
                balance -= bet;
            }
            System.out.println("Spinning...");
            row = spinRow();
            payout = getPayout(row, bet);
            if(payout > 0){
                System.out.println("You won $" + payout);
                balance += payout;
            }
            else{
                System.out.println("You lost this round!");
                sc.nextLine();
                System.out.print("Do you want to play again (Y/N)?: ");
                playAgain = sc.next().charAt(0);
                if(playAgain != 'Y' && playAgain != 'y')
                    break;
            }
        }
        System.out.println("GAME OVER! Your final balance is: $" + balance);
        sc.close();
    }
    static String[] spinRow(){
        Random random = new Random();
        String row[] = new String[3];
        String symbols[] = {"🍒", "🍉", "🍋", "⭐️", "💣"};
        for(int i = 0; i < 3; i++){
            row[i] = symbols[random.nextInt(0,5)];
        }
        System.out.println(row[0] +" | "+ row[1] +" | "+ row[2] + "\n");
        return row;
    }
    static int getPayout(String row[], int bet){
      if(row[0].equals(row[1]) && row[1].equals(row[2])){
        return switch(row[0]){
            case "🍒" -> bet * 2;
            case "🍉"-> bet *  4;
            case "🍋" -> bet * 6;
            case "⭐️" -> bet * 8;
            case "💣" -> bet * 10;
            default -> 0;
        };
      }
      else if(row[0].equals(row[1]) || row[1].equals(row[2])){
        return switch(row[0]){
            case "🍒" -> bet * 1;
            case "🍉"-> bet *  2;
            case "🍋" -> bet * 3;
            case "⭐️" -> bet * 4;
            case "💣" -> bet * 5;
            default -> 0;
        };
      }
      else{
        return 0;
      }
    }
} 
