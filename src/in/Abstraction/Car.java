package in.Abstraction;

public class Car extends Vehicle{


  private int noOfDoors;


    public Car() {
        super(4); // to call parent constructor we use super
    }

    @Override
    public void makeStartSound() {
        System.out.println("Vroooommmmmm.......");
    }
}
