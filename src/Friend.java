public class Friend {

    static int numOfFriends; //rather than all friend objects having diff copies they use the same copy
    String name;
    Friend(String name){
        this.name = name;
        numOfFriends++;
    }

    static void showFriends(){
        System.out.println("You have " + numOfFriends+ " friends!");
        //don't need 'this.' when working with static variables in methods
    }
}
