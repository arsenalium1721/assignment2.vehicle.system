public class Main {
    public static void main(String[] args) {
        car car1 = new car("Toyota",2024,4,"Petrol");

        motorcycle moto1= new motorcycle("Yamaha",2023,false);

        Truck truck1 = new Truck("Scania", 2009,14.5,6);

        Driver driver1 = new Driver("Erasyl","KZ076769");
        car1.SetDriver(driver1);
        moto1.SetDriver(driver1);
        truck1.SetDriver(driver1);
        Vehicle[] vehicles = {car1,moto1,truck1};
        for (Vehicle v : vehicles) {
            v.StartEngine();
            v.displayInfo();
            v.ShowDriver();
            v.StopEngine();
        }



    }
}