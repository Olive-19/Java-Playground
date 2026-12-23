import java.util.*;
import java.io.*;
public class CountDownTimer{
    public static void main(String[] args) {

        // JAVA COUNTDOWN TIMER PROGRAM

        System.out.println("\n*** JAVA COUNTDOWN TIMER ***\n");
        Scanner sc = new Scanner(System.in);
        Timer timer = new Timer();
        System.out.print("Enter the # of seconds to count down from: ");
        TimerTask task = new TimerTask(){
            int count = sc.nextInt();
            @Override
            public void run(){
                System.out.println(count);
                count --;
                if(count < 0){
                    System.out.println("Happy New Year");
                    timer.cancel();
                }
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000); 
        //(task, delay, period)
        // period = period between executions
        sc.close();
    }
}