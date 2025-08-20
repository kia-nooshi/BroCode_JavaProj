public class Main {
    public static void main(String[] args){

        //overloaded constructors = Allow a class to have multiple constructors
        //                          with a different parameter lists.
        //                          Enable objects to be initialized in various ways.

        //can create different objects with a varying degree of usernames
        User user1 = new User("Spongebob");
        User user2 = new User("Patrick", "PStar@aol.con");
        User user3 = new User("Squidward", "clarinetsquid@gmail.con", 34);
        User user4 = new User();


        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age);
        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age);
        System.out.println(user3.username);
        System.out.println(user3.email);
        System.out.println(user3.age);
        System.out.println(user4.username);
        System.out.println(user4.email);
        System.out.println(user4.age);



    }
}