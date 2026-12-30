package OOPS.Abstraction;

abstract class Vehicle {

    String brand;

    Vehicle(String brand){
        this.brand=brand;
    }

    abstract void startEngine();

    void display(){
        System.out.println("Brand: "+this.brand);
    }

}

class Car extends Vehicle{
    Car(String brand){
        super(brand);
    }
    
    @Override
    void startEngine(){
        System.out.println(brand+" Engine Started");
    }
}

public class AbstractClass{
    public static void main(String[] args) {

        Car car =new Car("BMW");

        car.display();
        

        System.out.println(car.brand);
        
    }
}

