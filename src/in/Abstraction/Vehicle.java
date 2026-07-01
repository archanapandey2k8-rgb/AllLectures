package in.Abstraction;

public abstract class Vehicle implements Transport { //abstract class
    private  int noOfTyres;


    public abstract void makeStartSound(); // this is abstract method
    public Vehicle(int noOfTyres) {
        this.noOfTyres = noOfTyres;
    }

    public int getNoOfTyres() {
        return noOfTyres;
    }

    public void setNoOfTyres(int noOfTyres) {
        this.noOfTyres = noOfTyres;
    }

    @Override
    public void getSetGo() {
        System.out.println("Going Somewhere.....");
    }

    public void commute(){
        System.out.println("Going...");
    }
}
