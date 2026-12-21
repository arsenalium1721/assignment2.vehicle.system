public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;
    public Truck(String brand,int year,double capacity,int numAxles) {
        super(brand,year);
        this.capacity=capacity;
        this.numAxles=numAxles;

    }
    @Override
    public void StartEngine() {
        System.out.println("Truck Engine has Started");
    }
    @Override
    public void StopEngine() {
        System.out.println("Truck Engine has stopped");
    }
}
