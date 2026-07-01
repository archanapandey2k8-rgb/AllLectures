package in.polymorphism;

public class Vehicle {
    private int noOfTyres;

    public Vehicle(int noOfTyres) {
        this.noOfTyres = noOfTyres;
    }

    public int getNoOfTyres() {
        return noOfTyres;
    }

    public void start(){
        System.out.println("Veicle is starting...");
    }
}
