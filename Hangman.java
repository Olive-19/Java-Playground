import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Hangman {
    public static void main(String[] args) {
        
        // JAVA HANGMAN GAME

        String filePath = "words.txt";
        ArrayList<String> words = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while((line = reader.readLine()) != null){
            words.add(line.trim());
        }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
        }
        catch(IOException e){
            System.out.println("Error: Something went wrong");
        }
        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));
        System.out.println(word);

        // String word = "pizza";
        Scanner sc = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;
        char guess;

        for(int i = 0; i < word.length(); i++)
            {
            wordState.add('_');
        }
        System.out.println("*** JAVA HANGMAN GAME ***");

        while(wrongGuesses < 6)
        {
        System.out.println(getHangmanArt(wrongGuesses));
        System.out.print("Word: ");
        for(char c: wordState){
            System.out.print(c + " ");
        }
        System.out.println();
        System.out.print("Guess a letter: ");
        guess = sc.next().toLowerCase().charAt(0);

        if(word.indexOf(guess) >= 0){
            System.out.println("Correct guess\n");
        
        for(int i = 0; i < word.length(); i++){
            if(word.charAt(i) == guess){
                wordState.set(i, guess);
            }
        }
        if(!wordState.contains('_')){
          System.out.println(getHangmanArt(wrongGuesses));
          System.out.println("YOU WIN!!!");
          System.out.println("The word was: "+ word);
          System.out.println("Number of wrong guesses: " + wrongGuesses);
          break;
        }
        }
        else{
        wrongGuesses++;
        System.out.println("Wrong guess!\n");
        }
        }
        if(wrongGuesses == 6){
            System.out.println("GAME OVER!!!");
            System.out.println("The word was "+ word);
        }
        sc.close();
    }
    static String getHangmanArt(int wrongGuesses){
        return switch(wrongGuesses){
            case 0 -> """
                     
                   
                    
                      """;
            case 1 -> """
                       O
                   
                    
                      """;

            case 2 -> """
                       O
                       |
                    
                      """;

            case 3 -> """
                       O
                      /|
                    
                      """;

            case 4 -> """
                       O
                      /|\\
                    
                      """;

            case 5 -> """
                       O
                      /|\\
                      / 
                      """;
         
            case 6 -> """
                       O
                      /|\\
                      / \\
                      """;
         
             
            default -> "Something went wrong";
        };
    }
}
