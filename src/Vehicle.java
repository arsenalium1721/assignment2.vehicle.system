public abstract class Vehicle {
    private String brand;
    private int year;
    private Driver driver;
    public Vehicle(String brand,int year) {
        this.brand=brand;
        this.year=year;
    }
    public void SetDriver(Driver driver){
        this.driver = driver;

    }
    public void ShowDriver(){
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
    public void displayInfo() {
        System.out.println(brand);
        System.out.println(year);
    }
    public abstract void StartEngine();
    public abstract void StopEngine();


}