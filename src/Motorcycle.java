/** A motorcycle, with or without a sidecar. Direct subclass of Vehicle. */
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: engine started with the start button.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine stopped with the kill switch.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
