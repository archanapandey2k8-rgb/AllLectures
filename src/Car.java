class Car {
    int noOfWheels;
    int noOfDoors;
    int maxSpeed;
    String name;
    String modelNUmber;
    String companyName;

    public Car(int noOfWheels, int noOfDoors, int maxSpeed, String name, String modelNUmber, String companyName) {
        this.noOfWheels = noOfWheels;
        this.noOfDoors = noOfDoors;
        this.maxSpeed = maxSpeed;
        this.name = name;
        this.modelNUmber = modelNUmber;
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return "Car{" +
                "noOfWheels=" + noOfWheels +
                ", noOfDoors=" + noOfDoors +
                ", maxSpeed=" + maxSpeed +
                ", name='" + name + '\'' +
                ", modelNUmber='" + modelNUmber + '\'' +
                ", companyName='" + companyName + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Car thar = new Car(4,4,120,
                "Thar","XYza", "Mahindra");
//        System.out.println(thar.toString());
        System.out.println(thar);
    }
}      // to String is used for object description..
