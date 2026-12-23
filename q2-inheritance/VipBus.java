// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class VipBus extends IntercityBus {
    public VipBus(String registrationNumber, String brand, int capacity,
                  double baseFare, String company) {
        super(registrationNumber, brand, capacity, baseFare, company);
    }

    @Override
    public double calculateFare(double distanceKm) {
        return 1.5 * super.calculateFare(distanceKm);
    }
}