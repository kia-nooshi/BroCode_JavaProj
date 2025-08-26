public class Main {
    public static void main(String[] args){

        //Wrapper classes = Allow primitive values (int, char, double, boolean)
        //                  to be used as objects. "Wrap them in an object"
        //                  Generally, don't wrap primitives unless you need an object.
        //                  Allows use of Collections Framework and static Utility Methods.

//        Integer a = new Integer(123);
//        Double b = new Double(3.14);
//        Character c = new Character('$');
//        Boolean d = new Boolean(true);
        //dont do it ^ that way anymore

        //Use autoboxing instead
//        Integer a = 123;
//        Double b = 3.14;
//        Character c = '$';
//        Boolean d = true;
//        //similar to how we declare and assign strings
//        String e = "Pizza";
        //Unboxing reverts a wrapper class back to its primitive
        //int x = a; //set object to equal the primitive value

//        String a = Integer.toString(123);
//        String b = Double.toString(3.14);
//        String c = Character.toString('@');
//        String d = Boolean.toString(false);
//
//        String x = a + b + c + d;
//        System.out.println(x);

        int a = Integer.parseInt("123");
        double b = Double.parseDouble("3.14");
        char c = "Pizza".charAt(0);
        boolean d = Boolean.parseBoolean("true");

        //String x = a + b + c + d; wont work now since we mix and match data types

        char letter = 'E';
        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isUpperCase(letter));





    }
}