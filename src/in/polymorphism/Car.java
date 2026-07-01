package in.polymorphism;

public class Car extends Vehicle{

    public Car(){
        super(4);
    }
    @Override
    public void start() {
        System.out.println("Car is Started");
    }
}
