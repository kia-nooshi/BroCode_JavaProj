public class Main {
    public static void main(String[] args){

        //can initialize like this
//        Car car1 = new Car("Supra", "White");
//        Car car2 = new Car("AE86", "Black");
//        Car car3 = new Car("Skyline", "Blue");


        //list data type of the array (it is Car here)
        //Car[] cars = {car1, car2, car3};
        Car[] cars = {new Car("Supra", "White"),
                new Car("AE86", "Black"),
                new Car("Skyline", "Blue")};
        //Car[] cars = new Car[3];

//        for (int i = 0; i < cars.length; i++){
//            cars[i].drive();
//        }


        //can change the color of the car (value of an attribute)
        for (Car car : cars) {
            car.color = "red";
        }
        for (Car car : cars) {
            car.drive();
        }




    }
}