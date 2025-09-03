public class Main {
    public static void main(String[] args){

        //Anonymous Class = A class that doesn't have a name. Cannot be reused.
        //                  Add custom behavior without having to create a new class.
        //                  Often used for one time uses (TimerTask, Runnable, callbacks)

        Dog dog1 = new Dog();
        //TalkingDog talkingDog = new TalkingDog();
        // rather than creating a new class for the one-off talking dog
        // we can use an anonymous class


        //anonymous class
        Dog dog2 = new Dog(){
            @Override
            void speak(){
                System.out.println("Scooby Doo says *ruh roh*");
            }
        };


        dog1.speak();
        dog2.speak();
        //talkingDog.speak();

    }
}