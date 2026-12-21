public class Driver {
    private String Name;
    private String LicenseNumber;
    public Driver(String Name,String LicenseNumber){
        this.Name=Name;
        this.LicenseNumber=LicenseNumber;
    }

    public void displayDriverInfo(){
        System.out.println(Name);
        System.out.println(LicenseNumber);
    }

}
