// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class Trotro extends Vehicle {
    public Trotro(String registrationNumber, String brand, int capacity, double baseFare) {
        super(registrationNumber, brand, capacity, baseFare);
    }

    @Override
    public double calculateFare(double distanceKm) {
        return baseFare + 0.80 * distanceKm;
    }
}