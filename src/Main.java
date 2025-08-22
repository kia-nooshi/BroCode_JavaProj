public class Main {
    public static void main(String[] args){
        //.toString() = Method inherited from the Object class.
        //              Used to return a string representation of an object
        //              By default, it returns a hash code as a unique identifier.
        //              It can be overridden to provide meaningful details.



        Car car1 = new Car("Toyota", "Supra", 1998, "White");
        Car car2 = new Car("Nissan", "Skyline GTR", 1994, "Blue");

        System.out.println(car1); // returns hash Code
        System.out.println(car2);
        //can override hashcode with method overriding and after it prints what we want

    }
}