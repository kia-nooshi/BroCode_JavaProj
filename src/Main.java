public class Main {
    public static void main(String[] args){
        //Object = An entity that holds data (attributes)
        //         and can perform actions (methods)
        //         It is a reference data type
        //         store it in a location known as the heap


        Car car = new Car();
        Car car2 = new Car();

        System.out.println(car.make + " " + car.model);
        System.out.println(car2.make + " " + car2.model);

        car.isRunning = false; //can set new values to the attributes as well

        // System.out.println(car);  prints the memory address since it is a reference

        //use dot operator to get a specific attribute;
        System.out.println(car.make);
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.price);
        System.out.println(car.isRunning);


        car.start();
        System.out.println(car.isRunning);
        car.stop();
        System.out.println(car.isRunning);

        car.drive();

        car.brake();


    }
}