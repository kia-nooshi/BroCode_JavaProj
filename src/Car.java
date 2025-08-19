public class Car {

    String make = "Nissan";
    String model = "Skyline GTR";
    int year = 1994;
    double price = 89000.99;
    boolean isRunning = true;

    void start(){
        isRunning = true;
        System.out.println("You start the engine");

    }

    void stop(){
        isRunning = false;
        System.out.println("You Stop the engine");
    }

    void drive(){
        System.out.println("You drive the " + model);
    }

    void brake(){
        System.out.println("You brake the " + model);

    }
}
