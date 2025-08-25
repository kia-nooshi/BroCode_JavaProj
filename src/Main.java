import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args){

        //They help protect object data and add rules for accessing or modifying them.
        //GETTERS = Methods that make a field READABLE. get to read
        //SETTERS = Methods that make a field WRITEABLE. set to write


        Car car = new Car("Ferrari", "Red", 10000);

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

        car.setColor("Blue");
        car.setPrice(5000);


        //System.out.println(car.color + " " + car.model + " " + car.price); instead of this use the get methods
        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());





    }
}