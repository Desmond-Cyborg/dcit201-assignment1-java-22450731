// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String registrationNumber, String brand, double baseFare,
                boolean airConditioned) {
        super(registrationNumber, brand, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double distanceKm) {
        double fare = super.calculateFare(distanceKm);
        return airConditioned ? fare * 1.20 : fare;
    }
}