import java.sql.SQLOutput;
import java.util.HashMap;

public class Main {
    public static void main(String[] args){
        //HashMap = A data structure that stores key-value pairs
        //          Keys are unique, but Values can be duplicated
        //          Does not maintain any order, but is memory efficient
        //          HashMap<Key, Value>

        HashMap<String, Double> map = new HashMap<>();

        map.put("apple", 0.50);
        map.put("orange", 0.75);
        map.put("banana", 0.25);
        //map.put("orange", 0.45); the second key-value overrides the original
        map.put("coconut", 1.00);

        map.remove("apple");

        System.out.println(map);

        System.out.println(map.get("coconut")); //get me value when key is apple

        System.out.println(map.containsKey("apple")); //is there a key of apple, returns a boolean

        if(map.containsKey("apple")){
            System.out.println(map.get("apple"));
        }else{
            System.out.println("Key not found");
        }

        System.out.println(map.containsValue(1.00)); //is there anything that has a value of 1.00, returns a boolean
        //be careful of data type in contains value

        System.out.println(map.size()); //returns number of key-value pairs

        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }


    }
}