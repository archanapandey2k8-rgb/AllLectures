package in.polymorphism;

public class Plane extends Vehicle {

    public Plane(){
        super(4);
    }

  @Override
    public void start() {
        super.start();
        System.out.println("Plane is taking off");
    }
}
