/** A passenger car. Direct subclass of Vehicle. */
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // the common fields are set by Vehicle
        this.doors = doors;
        this.fuelType = (fuelType == null || fuelType.isBlank()) ? "Unknown" : fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with the ignition key.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // reuse the common part
        System.out.println("Doors: " + doors + ", Fuel type: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
