package in.polymorphism;

public class Overloading {

    public int sum (int a , int b){
        return a+b;
    }

    public int sum (int a , int b, int c, int d){
        return a+b+c+d;
    }

    public String sum(String a, String b){
        return a+b;
    }

    public static void main(String[] args) {
        Overloading overload = new Overloading();
        System.out.println(overload.sum(6,6));
        System.out.println(overload.sum("a", "b")); // concatenate
        System.out.println(overload.sum(5,8,9,10));
        System.out.println(overload.sum("1", "6"));
    }
}
