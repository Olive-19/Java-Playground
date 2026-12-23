import java.util.Scanner;
import java.util.Random;
public class NumberGuessingGame {
    public static void main(String args[]){

        // NUMBER GUESSING GAME

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int guess = 0, attempts = 0,  min = 0, max = 0;
        int randomNumber = random.nextInt(min, max+1);

        System.out.println("*** NUMBER GUESSING GAME ***\n");
        System.out.print("Enter the minimum bound: ");
        min = sc.nextInt();
        System.out.print("Enter the upper bound: ");
        max = sc.nextInt();
        do { 
        System.out.printf("Guess a number (%d-%d): ", min, max);
        guess = sc.nextInt();
        attempts++;
       
        if( guess < randomNumber) {
            System.out.println("TOO LOW! Try again\n");
        }
        else if(guess > randomNumber){
            System.out.println("TOO HIGH! Try again\n");
        }
        else{
            System.out.println("\nCORRECT! The number was " + randomNumber);
            System.out.println("Number of Attempts: " + attempts);
        }
        } while (guess != randomNumber);
        sc.close();
    }
}
