public class Fish extends Animal{

    //use this to annotate that the method is being overridden from the parent class
    //@Override provides a system of checks and balances
    @Override
    void move(){
        System.out.println("This animal is swimming.");
    }
}
