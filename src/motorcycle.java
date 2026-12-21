public class motorcycle extends Vehicle {
    private boolean hasSidecar;
    public motorcycle(String brand,int year,boolean hasSidecar) {
        super(brand,year);
        this.hasSidecar=hasSidecar;
    }
    @Override
    public void StartEngine() {
        System.out.println("Car engine has started");
    }
    @Override
    public void StopEngine() {
        System.out.println("Car engine stopped");
    }


}
