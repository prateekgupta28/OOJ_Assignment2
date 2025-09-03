class Vehicle {
    String regNo, ownerName, vehicleType;
    static int vehicleCount = 0;
    static {
        System.out.println("Welcome to CDAC Vehicle Registration Portal");
    }

    public Vehicle(String ownerName, String vehicleType) {
        vehicleCount++;
        this.regNo = "MH-2025-" + vehicleCount;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    public String getRegNo() {
        return regNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void displayDetails() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("---------------------------");
    }
}
public class VehicalRegistration {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Prateek", "Car");
        Vehicle v2 = new Vehicle("Soumyaupta", "Bike");
        Vehicle v3 = new Vehicle("Rahul", "Truck");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
    }
}