import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //ArrayList = A resizeable array that stores objects (autoboxing)
        //            Arrays are fixed in size, but ArrayLists can change.

        Scanner scanner = new Scanner(System.in);

//        ArrayList<String> fruits = new ArrayList<>();
//
//        //use .add to add elements
//        fruits.add("Apple");
//        fruits.add("Orange");
//        fruits.add("Banana");
//        fruits.add("Coconut");
//
//        //use .remove(index) to remove element at that index
//        fruits.remove(1);
//        //.set(index, replacement) replaces value at index with another value
//        fruits.set(0, "Pineapple");
//
//        //.get gets element at certain index
//        System.out.println(fruits.get(0));
//        //.size gets the total number of elements of array list
//        System.out.println(fruits.size());
//
//        //to sort arraylist use 'Collections' Framework and call the .sort() method then pass in array list
//        Collections.sort(fruits);
//
//        System.out.println(fruits);
//
//        //use enhanced for loop to iterate through array list
//        for(String fruit: fruits){
//            System.out.println(fruit);
//
//        }


        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the # of food you would like: ");
        int numOfFood = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i <= numOfFood ; i++){
            System.out.print("Enter food #" + i + ": ");
            String food = scanner.nextLine();
            foods.add(food);

        }

        System.out.println(foods);


        scanner.close();
    }
}