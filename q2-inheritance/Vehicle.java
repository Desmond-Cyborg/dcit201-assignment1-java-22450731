// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class Vehicle {
    private final String registrationNumber;
    private final String brand;
    private final int capacity;
    protected final double baseFare;

    public Vehicle(String registrationNumber, String brand, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getBrand() {
        return brand;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double distanceKm) {
        return baseFare + 1.50 * distanceKm;
    }

    public String getDetails() {
        return getClass().getSimpleName()
                + " | Registration: " + registrationNumber
                + " | Brand: " + brand
                + " | Capacity: " + capacity
                + " | Fare: GHS " + String.format("%.2f", calculateFare(20));
    }
}
