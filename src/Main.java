import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args){

        // Timer = Class that schedules tasks at specific times or periodically,
        // Useful for: sending notifications, scheduled updates, repititive actions

        // timerTask = represents the task that will be executed by the timer,
        // you will extend the timertask class to define your task,
        // create a subclass of timertask and @override run()

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter # of seconds to countdown from: ");
        int response = scanner.nextInt();
        Timer timer =  new Timer();
        TimerTask task = new TimerTask() {

           int count = response;
            @Override
            public void run() {
                System.out.println(count);
                count--;
                if (count < 0){
                    System.out.println("HAPPY NEW YEAR");
                    timer.cancel();
                }
            }
        };

        timer.scheduleAtFixedRate(task,0, 1000);//(task, delay, period)

    }
}
