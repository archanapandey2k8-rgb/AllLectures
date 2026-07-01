package in.gettersetter;

public class Car {
    private String color;
    private double fuelLevel;
    private long costOfPurchase;
    private String model;

    public Car(String color, double fuelLevel, long costOfPurchase, String model) {
        this.color = color;
        this.fuelLevel = fuelLevel;
        this.costOfPurchase = costOfPurchase;
        this.model = model;
    }

    public String getColor(){
         return color;
     }
    public void SetColor(String color){
      this.color = color ;
      if (color.equals("Yellow")){
          System.out.println("pagal hai kya");
      }else{
          this.color = color;
      }
    }
     public String getModel(){
         return model;
     }
}
