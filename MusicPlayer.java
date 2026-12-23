import java.util.Scanner;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
public class MusicPlayer{
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        String filePath = "MontagemElder.wav";
        File file = new File(filePath);
        System.out.println("\n*** JAVA MUSIC PLAYER ***");
        
        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) 
        {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            String response = "";
            while(!response.equals("Q")){
                System.out.print("\nP: Play\nS: Stop\nR: Reset\nQ: Quit\nEnter your choice: ");
                response = sc.nextLine().trim().toUpperCase();
                System.out.println();
                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid value");
                }

            }
        } 
        catch(FileNotFoundException e){
            System.out.println("File Not found. Check file path");
        }
        catch (IOException e) {
            System.out.println("Something went wrong");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        finally
        {
            System.out.println("Bye!");
        sc.close();
    }
    }
}