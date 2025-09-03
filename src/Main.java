public class Main {
    public static void main(String[] args){

        //Generics = A concept where you can write a class, interface or method
        //           that is compatible with different data types.
        //           <T, U> type parameter (placeholder that gets replaced with a real type)
        //           <String> type argument (specifies the type)

//        ArrayList<String> fruits = new ArrayList<>();
//
//        fruits.add("apple");
//        fruits.add("orange");
//        fruits.add("banana");

        Box<Double> box = new Box<>(); //<Double> is the type argument
        box.setItem(4.13);
        System.out.println(box.getItem());

        Product<String, Double> product1 = new Product<>("apple", 0.50);
        Product<String, Integer> product2 = new Product<>("Ticket", 15);

        System.out.println(product1.getItem());
        System.out.println(product1.getPrice());


        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());




    }
}