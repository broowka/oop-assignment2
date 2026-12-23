import java.util.ArrayList;
import java.util.List;

/**
 * A driver who can be assigned to one or more vehicles.
 * A driver exists independently of the vehicles (aggregation).
 */
public class Driver {

    private String name;
    private String licenseNumber;
    private List<Vehicle> vehicles = new ArrayList<>();

    public Driver(String name, String licenseNumber) {
        this.name = (name == null || name.isBlank()) ? "Unknown" : name;
        this.licenseNumber =
                (licenseNumber == null || licenseNumber.isBlank()) ? "Unknown" : licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }

    // Default (package-private) access: only Vehicle.setDriver() should call
    // these two methods, so they are not part of the public interface.
    void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public int getVehicleCount() {
        return vehicles.size();
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
