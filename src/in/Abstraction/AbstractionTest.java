package in.Abstraction;

public class AbstractionTest {
    public static void main(String[] args) {

//        Vehicle veh = new Vehicle(2); it can only be extended we are not able to make object
        Car car = new Car();
        car.commute();
        car.makeStartSound();
        car.getSetGo();
    }
}
