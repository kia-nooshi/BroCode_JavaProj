public class MyRunnable implements Runnable{

    @Override //program does not end until all threads are done
    public void run(){
        for(int i = 1; i <= 10; i++){
            //this does not work since we are on the it runs on the same thread so
            // there is no way for the timer to run simultaneous to the user input

            try{
                Thread.sleep(1000); //when you use Thread it refers to the current thread we are working with
            }catch(InterruptedException e){
                System.out.println("Thread was interrupted");
            }

            if(i == 10){
                System.out.println("Time is up!");
                System.exit(0); //this will exit the program after the condition we want is met.
            }

        }
    }
}
