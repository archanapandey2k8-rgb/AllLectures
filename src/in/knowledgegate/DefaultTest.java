package in.knowledgegate;

import in.kgcoding.AccessModifier;

public class DefaultTest {
    public static void main(String[] args) {
        AccessModifier Car = new AccessModifier("Yellow",12,
                34567,"Toyota");
        System.out.println(Car);
//        Car.costOfPurchase = 234568; it is not aaccessible as it is default
//        it can be accessed only in package
    }
}
