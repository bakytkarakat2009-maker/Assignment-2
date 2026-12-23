public class Main {
    public static void main(String[] args) {
        // Create drivers. The same Driver object can be assigned to more than one vehicle.
        Driver driver1 = new Driver("Alex Morgan", "DL-10025");
        Driver driver2 = new Driver("Taylor Reed", "DL-20418");

        // Create different vehicle objects.
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        // Associate drivers with vehicles.
        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        // Polymorphism: one Vehicle array stores different subclasses.
        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            System.out.println("================================");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            System.out.println("--- Driver Information ---");
            Driver assignedDriver = vehicle.getDriver();
            if (assignedDriver != null) {
                assignedDriver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }
        System.out.println("================================");
        System.out.println("Vehicle management process completed.");
    }
}
