public class Car {

    // private access modifier makes it unable to be accessed
    private String model; //can also add final keyword to add an extra layer of security if you do not want the variable to be writeable
    private String color;
    private int price;

    Car(String model, String color, int price){
        this.model = model;
        this.color = color;
        this.price = price;
    }

    String getModel(){
        return this.model;
    }

    String getColor(){
        return this.color;
    }

    String getPrice(){
        return "$" + this.price;
    }

    void setColor(String color){
        this.color = color;
    }

    void setPrice(int price){
        if(price < 0){
            System.out.println("Price can't be less than 0");
        }else{
            this.price = price;
        }
    }
}
