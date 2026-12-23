import java.util.Scanner;
import java.time.LocalTime;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import java.awt.Toolkit;

public class AlarmClock2 implements Runnable {

    // extension to AlarmClock.java

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner sc;

    AlarmClock2(LocalTime alarmTime, String filePath, Scanner sc) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.sc = sc;
    }
    
    @Override
    public void run(){
        while(LocalTime.now().isBefore(alarmTime)){
            try {
            Thread.sleep(1000);
            LocalTime now = LocalTime.now();
            System.out.printf("\r%02d : %02d : %02d", now.getHour(), now.getMinute(), now.getSecond());
             }
            catch(InterruptedException e){
            System.out.println("Thread was interrupted");
            }
            }
            System.out.println("\n\n** ALARM NOISES **");
            // Toolkit.getDefaultToolkit().beep(); // Play this beep when sound is unavailable
            playSound(filePath);
        }
        private void playSound(String filePath){

            File audioFile = new File(filePath);
           
            try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {
                
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("Press Enter/return to stop the alarm");
            sc.nextLine();
            System.out.println("Alarm Closed");
            clip.stop();

            } catch (UnsupportedAudioFileException e) {
                System.out.println("Error: Audio file format is not supported");
            }
            catch(LineUnavailableException e){
                System.out.println("Error: Audio is unavailable");

            }
            catch(IOException e){
                System.out.println("Error: Unable to read audio file");
            }
            finally{
                sc.close();
            }
        }
 }
