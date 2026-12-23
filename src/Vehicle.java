/**
 * Abstract superclass for every vehicle in the system.
 * It stores the data all vehicles share and forces each subclass
 * to define how its own engine starts and stops.
 */
public abstract class Vehicle {

    // protected: subclasses use these fields directly in their messages
    protected String brand;
    protected int year;

    // private: the driver can only be changed through setDriver()
    private Driver driver;

    public Vehicle(String brand, int year) {
        // A missing brand is replaced so that it is never null later on
        this.brand = (brand == null || brand.isBlank()) ? "Unknown" : brand;
        this.year = year;
    }

    // Each subclass must provide its own version of these methods
    public abstract void startEngine();

    public abstract void stopEngine();

    /** Prints the data common to all vehicles. */
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    /**
     * Assigns a driver to this vehicle and keeps both sides of the
     * association in sync. Passing null removes the current driver.
     */
    public void setDriver(Driver newDriver) {
        if (driver == newDriver) {
            return;
        }
        if (driver != null) {
            driver.removeVehicle(this);
        }
        driver = newDriver;
        if (driver != null) {
            driver.addVehicle(this);
        }
    }

    /** Prints the assigned driver, or a message if there is none. */
    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public Driver getDriver() {
        return driver;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}
