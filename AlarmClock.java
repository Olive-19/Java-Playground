import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class AlarmClock{
    public static void main(String[] args) {

        // JAVA ALARM CLOCK

        String inputTime;
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "MontagemElder.wav";

        System.out.println("\n\n*** JAVA ALARM CLOCK ***");
        
        while(alarmTime == null)
        {    
        try
        { 
         System.out.print("Enter the alarm time (HH:MM:SS): ");
        inputTime = sc.nextLine();
        alarmTime = LocalTime.parse(inputTime, formatter);
        System.out.println("Alarm set for "+ alarmTime);
        }
        catch(DateTimeParseException e){
        System.out.println("Error: Invalid format used");
        }
        }
        AlarmClock2 alarm = new AlarmClock2(alarmTime, filePath, sc);
        Thread alarmthread = new Thread(alarm);
        alarmthread.start();
       }
       }