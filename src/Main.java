import java.util.Timer;
import java.util.TimerTask;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Java Countdown Timer Program
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter # of seconds to countdown from: ");
        int countdown = scanner.nextInt();
        scanner.nextLine();

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int counter = countdown;
            @Override
            public void run() {
                System.out.println(counter);
                counter--;
                if(counter < 0){
                    System.out.println("BOOM!");
                    timer.cancel();
                }
            }
        };


        //timer.schedule(task, 0, 1000); this also works
        timer.scheduleAtFixedRate(task, 0, 1000); //(task, delay, period)
        scanner.close();


    }
}