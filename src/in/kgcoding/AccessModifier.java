package in.kgcoding;

public class AccessModifier {
    public String color;
    private double fuelLevel;
    long costOfPurchase;// Default test
    public String model;

    @Override
    public String toString() {
        return "AccessModifier{" +
                "color='" + color + '\'' +
                ", fuelLevel=" + fuelLevel +
                ", costOfPurchase=" + costOfPurchase +
                ", model='" + model + '\'' +
                '}';
    }
    public AccessModifier(){

    }

    public AccessModifier(String color, double fuelLevel, long costOfPurchase, String model) {
        this.color = color;
        this.fuelLevel = fuelLevel;
        this.costOfPurchase = costOfPurchase;
        this.model = model;
    }
}
