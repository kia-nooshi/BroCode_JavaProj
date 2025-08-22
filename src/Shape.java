public abstract class Shape {
    //adding abstract keyword before class means that we cannot create any shape objects

    abstract double area(); //Abtract method

    void display(){ // Concrete method, in abstract classes concrete classes are inherited
        System.out.println("This is a shape");
    }

}
