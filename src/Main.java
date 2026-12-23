/** Demonstrates the Vehicle Management System. */
public class Main {

    public static void main(String[] args) {
        // 1. Create the vehicles
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);

        // 2. Create the drivers
        Driver alice = new Driver("Alice Brown", "AB-123456");
        Driver bob = new Driver("Bob Smith", "BS-654321");

        // 3. Assign drivers: Alice is shared by three vehicles
        car.setDriver(alice);
        motorcycle.setDriver(alice);
        electricCar.setDriver(alice);
        truck.setDriver(bob);

        // 4. One array holds every type of vehicle
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        // 5. The overridden version of each method is chosen at run time
        System.out.println("=== Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue; // skip empty array slots
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        // 6. Show the driver of each vehicle
        System.out.println("=== Drivers ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            System.out.print(vehicle.getBrand() + " -> ");
            vehicle.displayDriver();
        }

        System.out.println();
        System.out.println(alice.getName() + " drives " + alice.getVehicleCount() + " vehicle(s)");
        System.out.println(bob.getName() + " drives " + bob.getVehicleCount() + " vehicle(s)");
    }
}
