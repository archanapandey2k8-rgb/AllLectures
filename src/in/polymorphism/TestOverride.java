package in.polymorphism;

public class TestOverride {
    public static void main(String[] args) {
        Vehicle v = new Vehicle(2);
        Car c = new Car();
        Plane p = new Plane();
        v.start();
        c.start();
        p.start(); // yahan ek start method hai parent ka jisko child apne way
        // mei define kiya hai aur sabka ans alag alag aayega..

    }
}
