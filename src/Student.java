public class Student {

    String name ;
    int age;
    double gpa;
    boolean isEnrolled;

    Student(String a, int b, double c ){
        //use 'this' keyword to assign the attributes
        //refers to the object we are currently constructing
        //its similar to replacing this with student
        //parameter names dont have to be the same as attribute names
        //don't always need to pass an argument for ones that will not change you can just set it
        this.name = a;
        this.age = b;
        this.gpa = c;
        this.isEnrolled = true;
    }

    void study(){
        System.out.println(this.name + " is studying");
        //'this' refers to the object we are currently working on
    }


}
