import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        //Threading = Allows a program to run multiple tasks simultaneously
        //            Helps improve performance with time-consuming operations
        //            (File I/O, network communications, or any background tasks)

        //How to create a Thread
        //Option 1. Extend the Thread class (simpler)
        //Option 2. Implement the Runnable interface (better)

        Scanner scanner = new Scanner(System.in);
        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);
        thread.setDaemon(true); //this will make the other thread end as soon as the main thread is finished
        thread.start();
        System.out.println("You have 10 seconds to enter your name");
//        for(int i = 1; i <= 5; i++){
//            //this does not work since we are on the it runs on the same thread so
//            // there is no way for the timer to run simultaneous to the user input
//
//            try{
//                Thread.sleep(1000); //when you use Thread it refers to the current thread we are working with
//            }catch(InterruptedException e){
//                System.out.println("Thread was interrupted");
//            }
//
//            if(i == 5){
//                System.out.println("Time is up!");
//            }
//
//        }
        System.out.print("Enter your Name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);


        scanner.close();
    }
}