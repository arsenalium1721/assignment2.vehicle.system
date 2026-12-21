public class car extends Vehicle {
    private int doors;
    private String FuelType;
    public car(String brand, int year, int doors, String Fueltype) {
        super(brand,year);
        this.doors= doors;
        this.FuelType=FuelType;
    }
    @Override
    public void StartEngine() {
        System.out.println("Car engine started");
    }

    @Override
    public void StopEngine() {
        System.out.println("Car engine stopped");
    }
}
