/**
 * Bonus class: multi-level inheritance (Vehicle -> Car -> ElectricCar).
 * Car is its direct superclass, Vehicle is its indirect superclass.
 */
public class ElectricCar extends Car {

    private int batteryKwh;

    public ElectricCar(String brand, int year, int doors, int batteryKwh) {
        super(brand, year, doors, "Electric"); // Car then calls Vehicle
        this.batteryKwh = batteryKwh;
    }

    @Override
    public void startEngine() {
        // brand is inherited from Vehicle through Car
        System.out.println(brand + " electric car: motor switched on silently.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor switched off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryKwh + " kWh");
    }

    public int getBatteryKwh() {
        return batteryKwh;
    }
}
