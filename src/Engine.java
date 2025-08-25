public class Engine {

    String type;

    Engine(String type){ //param names can be diff than arg names we can just rename them
        this.type = type;
    }

    void start(){
        System.out.println("You start the " + this.type + " engine");
    }
}
