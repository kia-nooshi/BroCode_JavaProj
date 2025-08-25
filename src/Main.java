public class Main {
    public static void main(String[] args){
        //Composition = Represents a "part-of" relationship between objects.
        //              For example, an engine is "part of" a Car.
        //              Allows complex objects to be constructed from smaller objects.


        Car car = new Car("Skyline Gtr", 1994, "V6");

        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);//this outputs the reference data type

        car.start();


    }
}