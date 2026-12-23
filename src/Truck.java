/** A cargo truck. Direct subclass of Vehicle. */
public class Truck extends Vehicle {

    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine preheated and started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine stopped, parking brake on.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, Axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
