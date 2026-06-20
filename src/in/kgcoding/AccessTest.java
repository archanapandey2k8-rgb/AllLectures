package in.kgcoding;

public class AccessTest {
    public static void main(String[] args) {
        AccessModifier Car = new AccessModifier();
        Car.color = "Blue";
        Car.model = "XYZ";
        Car.costOfPurchase = 234568;
        System.out.println(Car);
        AccessModifier Shift = new AccessModifier("Red",10,
                5000,"BMW");
        System.out.println(Shift);
    }

}
