package in.knowledgegate;

import in.gettersetter.Car;

public class GetterTest {
    public static void main(String[] args) {

        Car car = new Car("Red", 3,
                7000, "Maruti");
        System.out.println(car.getColor());
        System.out.printf("%s %s" , car.getColor() , car.getModel());
    }
}

