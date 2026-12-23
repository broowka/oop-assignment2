import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/** Simple tests that need no external libraries. */
public class VehicleSystemTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testCar();
        testMotorcycle();
        testTruck();
        testElectricCar();
        testDriverAssociation();
        testNullHandling();
        testVehicleArray();

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testCar() {
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        check("Car: super() sets brand and year",
                car.getBrand().equals("Toyota") && car.getYear() == 2021);
        check("Car: own fields are set",
                car.getDoors() == 4 && car.getFuelType().equals("Petrol"));
        check("Car: engine methods are overridden",
                outputOf(car::startEngine).contains("Toyota car: engine started")
                        && outputOf(car::stopEngine).contains("Toyota car: engine stopped"));
        check("Car: displayInfo prints common and own data",
                outputOf(car::displayInfo).contains("Brand: Toyota, Year: 2021")
                        && outputOf(car::displayInfo).contains("Doors: 4"));
    }

    private static void testMotorcycle() {
        Motorcycle motorcycle = new Motorcycle("Ural", 2015, true);
        check("Motorcycle: super() sets brand and year",
                motorcycle.getBrand().equals("Ural") && motorcycle.getYear() == 2015);
        check("Motorcycle: own field is set", motorcycle.hasSidecar());
        check("Motorcycle: engine methods are overridden",
                outputOf(motorcycle::startEngine).contains("start button")
                        && outputOf(motorcycle::stopEngine).contains("kill switch"));
    }

    private static void testTruck() {
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        check("Truck: super() sets brand and year",
                truck.getBrand().equals("Volvo") && truck.getYear() == 2018);
        check("Truck: own fields are set",
                truck.getCapacity() == 18.5 && truck.getNumAxles() == 3);
        check("Truck: engine methods are overridden",
                outputOf(truck::startEngine).contains("diesel")
                        && outputOf(truck::stopEngine).contains("parking brake"));
    }

    private static void testElectricCar() {
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);
        check("ElectricCar: constructor chain reaches Car and Vehicle",
                electricCar.getBrand().equals("Tesla")
                        && electricCar.getFuelType().equals("Electric")
                        && electricCar.getBatteryKwh() == 75);
        check("ElectricCar: overrides the Car version",
                outputOf(electricCar::startEngine).contains("motor switched on"));
    }

    private static void testDriverAssociation() {
        Driver first = new Driver("Alice", "A-1");
        Driver second = new Driver("Bob", "B-2");
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);

        car.setDriver(first);
        truck.setDriver(first);
        check("Driver: one driver is shared by two vehicles",
                car.getDriver() == truck.getDriver() && first.getVehicleCount() == 2);

        truck.setDriver(second);
        check("Driver: reassigning updates both drivers",
                first.getVehicleCount() == 1 && second.getVehicleCount() == 1);

        car.setDriver(first);
        check("Driver: assigning the same driver twice adds no duplicate",
                first.getVehicleCount() == 1);
    }

    private static void testNullHandling() {
        Car car = new Car(null, 2020, 4, null);
        check("Null: missing text becomes Unknown",
                car.getBrand().equals("Unknown") && car.getFuelType().equals("Unknown"));
        check("Null: vehicle without a driver is displayed safely",
                outputOf(car::displayDriver).contains("No driver assigned"));

        Driver driver = new Driver("Alice", "A-1");
        car.setDriver(driver);
        car.setDriver(null);
        check("Null: setDriver(null) removes the driver",
                car.getDriver() == null && driver.getVehicleCount() == 0);
    }

    private static void testVehicleArray() {
        Vehicle[] vehicles = {
            new Car("Toyota", 2021, 4, "Petrol"),
            new Motorcycle("Yamaha", 2019, false),
            new Truck("Volvo", 2018, 18.5, 3)
        };
        String[] expected = {"Toyota car", "Yamaha motorcycle", "Volvo truck"};

        boolean allCorrect = true;
        for (int i = 0; i < vehicles.length; i++) {
            if (!outputOf(vehicles[i]::startEngine).startsWith(expected[i])) {
                allCorrect = false;
            }
        }
        check("Array: each element runs its own overridden method", allCorrect);
    }

    /** Runs an action and returns everything it printed. */
    private static String outputOf(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.out.flush();
            System.setOut(original);
        }
        return buffer.toString();
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
}
