// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, String brand, int capacity,
                        double baseFare, String company) {
        super(registrationNumber, brand, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}