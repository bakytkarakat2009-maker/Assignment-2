/**
 * Abstract parent class for all vehicles in the system.
 */
public abstract class Vehicle {
    private String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /*
     * Default (package-private) access modifier:
     * this method can be accessed by classes in the same package.
     */
    String getVehicleCategory() {
        return "General vehicle";
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
        System.out.println("Category: " + getVehicleCategory());
    }
}
