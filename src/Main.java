public class Main {
    public static void main(String[] args){
        //static = makes a variable or method belong to the class
        //          rather than to any specific object.
        //          commonly used for utility methods or shared resources.

        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");
        Friend friend4 = new Friend("Mr. Krabs");
        Friend friend5 = new Friend("Gary");


        System.out.println(Friend.numOfFriends);
        //better to access it by class name because of Clarity
        // as it will show that it is static
        //System.out.println(friend2.numOfFriends);
        //System.out.println(friend3.numOfFriends);

        Friend.showFriends();

        Math.round(3.99); //round is static method which is a utility method

    }
}